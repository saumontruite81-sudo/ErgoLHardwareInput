package com.snain.ergolhardwareinput

import android.inputmethodservice.InputMethodService
import android.view.KeyEvent
import android.view.inputmethod.EditorInfo

/** Hardware-only IME. No logging, storage, network or text history. */
class ErgoLInputMethod : InputMethodService() {
    private val composer = ErgoLComposer()
    private val consumedKeys = mutableSetOf<Pair<Int, Int>>()

    override fun onStartInput(attribute: EditorInfo?, restarting: Boolean) {
        super.onStartInput(attribute, restarting)
        composer.reset()
        consumedKeys.clear()
    }

    override fun onFinishInput() {
        composer.reset()
        consumedKeys.clear()
        super.onFinishInput()
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.device?.isVirtual != false) return super.onKeyDown(keyCode, event)
        if (KeyEvent.isModifierKey(keyCode)) return super.onKeyDown(keyCode, event)

        val key = event.deviceId to keyCode
        fun consume(): Boolean {
            consumedKeys.add(key)
            return true
        }

        if (event.isCtrlPressed || event.isMetaPressed || event.isSymPressed ||
            (event.metaState and KeyEvent.META_ALT_LEFT_ON != 0)) {
            composer.reset()
            return super.onKeyDown(keyCode, event)
        }

        if (keyCode == KeyEvent.KEYCODE_DEL && composer.cancel()) return consume()

        val connection = currentInputConnection
        if (connection == null) {
            composer.reset()
            return super.onKeyDown(keyCode, event)
        }

        val altGr = event.metaState and KeyEvent.META_ALT_RIGHT_ON != 0
        val base = ErgoLKeymap.resolve(keyCode, false, false).first
        val alphabetic = base?.singleOrNull()?.isLetter() == true
        val shift = if (!altGr && alphabetic && event.isCapsLockOn)
            !event.isShiftPressed else event.isShiftPressed
        val (value, isDead) = ErgoLKeymap.resolve(keyCode, shift, altGr)

        if (value == null) {
            composer.reset()
            return super.onKeyDown(keyCode, event)
        }

        // Holding a dead key must not cycle through composition states.
        if (isDead && event.repeatCount > 0) return consume()
        val output = composer.accept(value, isDead)
        if (output != null && !connection.commitText(output, 1)) {
            composer.reset()
            return consume() // Never leak the untranslated QWERTY key on failure.
        }
        return consume()
    }

    override fun onKeyUp(keyCode: Int, event: KeyEvent): Boolean {
        if (consumedKeys.remove(event.deviceId to keyCode)) return true
        return super.onKeyUp(keyCode, event)
    }
}
