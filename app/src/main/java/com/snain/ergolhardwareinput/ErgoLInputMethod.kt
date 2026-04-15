package com.snain.ergolhardwareinput

import android.inputmethodservice.InputMethodService
import android.view.KeyEvent
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class ErgoLInputMethod : InputMethodService() {
    companion object {
        const val DEBUG = false
    }

    private var pendingDeadKey: String? = null

    override fun onCreate() {
        super.onCreate()
        if (DEBUG) logToFile("=== IME started ===")
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        val isPhysical = event.device?.isVirtual == false
        if (!isPhysical) return super.onKeyDown(keyCode, event)

        if (isPassthrough(keyCode, event)) return super.onKeyDown(keyCode, event)

        val shift = event.metaState and KeyEvent.META_SHIFT_ON != 0
        val altgr = event.metaState and KeyEvent.META_ALT_ON != 0
                || event.metaState and KeyEvent.META_ALT_RIGHT_ON != 0

        val inputKey = KeyEvent.keyCodeToString(keyCode)
            .removePrefix("KEYCODE_")
            .lowercase()

        val (value, isDead) = ErgoLKeymap.resolve(keyCode, shift, altgr)

        if (value == null) return super.onKeyDown(keyCode, event)

        handleChar(value, isDead, inputKey, shift, altgr)
        return true
    }

    private fun handleChar(value: String, isDead: Boolean, inputKey: String, shift: Boolean, altgr: Boolean) {
        val ic = currentInputConnection ?: return
        val pending = pendingDeadKey
        val mods = "shift=$shift  altgr=$altgr"

        if (pending != null) {
            val combined = ErgoLDeadKeys.combine(pending, value)
            when {
                combined == null -> {
                    val deadChar = deadKeyFallback(pending)
                    val output = "" //deadChar + value
                    logToFile("$mods  pending=$pending  input_key=$inputKey  ergol_key=$value  output=$output  new_pending=null")
                    ic.commitText(output, 1)
                    pendingDeadKey = null
                }
                combined.startsWith("*") -> {
                    logToFile("$mods  pending=$pending  input_key=$inputKey  ergol_key=$value  output=null  new_pending=$combined")
                    pendingDeadKey = combined
                }
                else -> {
                    logToFile("$mods  pending=$pending  input_key=$inputKey  ergol_key=$value  output=$combined  new_pending=null")
                    ic.commitText(combined, 1)
                    pendingDeadKey = null
                }
            }
        } else {
            if (isDead) {
                logToFile("$mods  pending=null  input_key=$inputKey  ergol_key=$value  output=  new_pending=$value")
                pendingDeadKey = value
            } else {
                logToFile("$mods  pending=null  input_key=$inputKey  ergol_key=$value  output=$value  new_pending=null")
                ic.commitText(value, 1)
            }
        }
    }

    private fun deadKeyFallback(deadKey: String): String {
        return when (deadKey) {
            "**"  -> "'"
            "*`"  -> "`"
            "*´"  -> "´"
            "*^"  -> "^"
            "*¨"  -> "¨"
            "*~"  -> "~"
            "*¯"  -> "¯"
            "*˘"  -> "˘"
            "*ˇ"  -> "ˇ"
            "*˚"  -> "˚"
            "*˙"  -> "˙"
            "*¸"  -> "¸"
            "*,"  -> ","
            "*˛"  -> "˛"
            "*/"  -> "/"
            "*µ"  -> "µ"
            "*¤"  -> "¤"
            "*\"" -> "\""
            else  -> deadKey.removePrefix("*")
        }
    }

    private fun isPassthrough(keyCode: Int, event: KeyEvent): Boolean {
        if (event.metaState and KeyEvent.META_CTRL_ON != 0) return true
        return keyCode in listOf(
            KeyEvent.KEYCODE_BACK,
            KeyEvent.KEYCODE_DEL,
            KeyEvent.KEYCODE_FORWARD_DEL,
            KeyEvent.KEYCODE_ENTER,
            KeyEvent.KEYCODE_TAB,
            KeyEvent.KEYCODE_DPAD_UP,
            KeyEvent.KEYCODE_DPAD_DOWN,
            KeyEvent.KEYCODE_DPAD_LEFT,
            KeyEvent.KEYCODE_DPAD_RIGHT,
            KeyEvent.KEYCODE_MOVE_HOME,
            KeyEvent.KEYCODE_MOVE_END,
            KeyEvent.KEYCODE_PAGE_UP,
            KeyEvent.KEYCODE_PAGE_DOWN,
            KeyEvent.KEYCODE_ESCAPE,
        )
    }

    fun logToFile(message: String) {
        if (!DEBUG) return
        try {
            val sdf = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault())
            val timestamp = sdf.format(Date())
            val file = File(getExternalFilesDir(null), "ergol_log.txt")
            file.appendText("$timestamp — $message\n")
        } catch (e: Exception) { /* silent */ }
    }
}