package com.mzstudio.eightballaim

import android.app.Activity
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val captureRequest = 4102

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
            setBackgroundColor(0xFF101820.toInt())
        }
        val title = TextView(this).apply {
            text = "8 BALL LIVE AIM ASSISTANT"
            textSize = 22f
            setTextColor(0xFF62E6F5.toInt())
        }
        val info = TextView(this).apply {
            text = "Live visual companion • no game modification or automated shot input"
            textSize = 14f
            setTextColor(0xFFFFFFFF.toInt())
            setPadding(0, 18, 0, 24)
        }
        val overlayButton = Button(this).apply { text = "Grant floating overlay permission" }
        overlayButton.setOnClickListener {
            if (!Settings.canDrawOverlays(this)) {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")))
            } else startOverlay()
        }
        val captureButton = Button(this).apply { text = "Enable live screen capture" }
        captureButton.setOnClickListener {
            val manager = getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
            startActivityForResult(manager.createScreenCaptureIntent(), captureRequest)
        }
        layout.addView(title); layout.addView(info); layout.addView(overlayButton); layout.addView(captureButton)
        setContentView(layout)
    }

    private fun startOverlay() {
        startService(Intent(this, AimOverlayService::class.java))
    }

    @Deprecated("Deprecated in Android API; retained for broad device compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == captureRequest && resultCode == RESULT_OK && data != null) {
            // Capture permission is intentionally not persisted. A foreground capture service
            // will be added in the next implementation stage.
            startOverlay()
        }
    }
}
