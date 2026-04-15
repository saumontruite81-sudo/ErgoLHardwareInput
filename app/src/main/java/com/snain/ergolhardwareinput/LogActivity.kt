package com.snain.ergolhardwareinput

import android.os.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.io.File

class LogActivity : AppCompatActivity() {

    private lateinit var textView: TextView
    private lateinit var scrollView: ScrollView
    private val handler = Handler(Looper.getMainLooper())
    private var lastSize = 0L

    private val refreshRunnable = object : Runnable {
        override fun run() {
            refreshLog()
            handler.postDelayed(this, 200)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        scrollView = ScrollView(this)
        textView = TextView(this).apply {
            setPadding(24, 24, 24, 24)
            textSize = 12f
            typeface = android.graphics.Typeface.MONOSPACE
        }
        scrollView.addView(textView)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        val editText = EditText(this)
        val clearBtn = Button(this).apply {
            text = "Empty logs"
            setOnClickListener {
                clearLog()
                editText.setText("")
            }
        }
        layout.addView(editText)
        layout.addView(clearBtn)
        layout.addView(scrollView)
        setContentView(layout)
    }

    override fun onResume() {
        super.onResume()
        handler.post(refreshRunnable)
    }

    override fun onPause() {
        super.onPause()
        handler.removeCallbacks(refreshRunnable)
    }

    private fun getLogFile(): File {
        val dir = getExternalFilesDir(null)
        return File(dir, "ergol_log.txt")
    }

    private fun refreshLog() {
        val file = getLogFile()
        if (!file.exists()) {
            textView.text = "No log file found"
            return
        }

        val currentSize = file.length()
        if (currentSize == lastSize) return

        lastSize = currentSize
        val content = file.readText()
        textView.text = content

        scrollView.post {
            scrollView.fullScroll(ScrollView.FOCUS_DOWN)
        }
    }

    private fun clearLog() {
        getLogFile().writeText("")
        lastSize = 0L
        textView.text = ""
    }
}