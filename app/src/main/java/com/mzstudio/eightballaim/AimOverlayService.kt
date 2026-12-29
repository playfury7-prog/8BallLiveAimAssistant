package com.mzstudio.eightballaim

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.TextView

class AimOverlayService : Service() {
    private lateinit var windowManager: WindowManager
    private var panel: LinearLayout? = null

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 14, 18, 14)
            setBackgroundColor(0xEE101820.toInt())
        }
        val header = TextView(this).apply {
            text = "MZ AIM  •  LIVE"
            setTextColor(0xFF62E6F5.toInt())
            textSize = 16f
            typeface = Typeface.DEFAULT_BOLD
        }
        val status = TextView(this).apply {
            text = "Overlay ready\nScreen analysis: not connected\nAim guidance: waiting for calibration"
            setTextColor(Color.WHITE)
            textSize = 12f
            setPadding(0, 10, 0, 10)
        }
        val close = TextView(this).apply {
            text = "CLOSE"
            setTextColor(0xFF62E6F5.toInt())
            gravity = Gravity.END
            setOnClickListener { stopSelf() }
        }
        root.addView(header); root.addView(status); root.addView(close)
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.TOP or Gravity.END; x = 24; y = 120 }
        windowManager.addView(root, params)
        panel = root
    }

    override fun onDestroy() {
        panel?.let { windowManager.removeView(it) }
        panel = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
