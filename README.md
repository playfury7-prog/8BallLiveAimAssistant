# 8 Ball Live Aim Assistant — Android starter

Target: POCO M2 Pro / Android / non-rooted.

## Included in this starter
- Kotlin Android app shell.
- Permission flow for Android floating overlays.
- Dark cyan floating menu overlay.
- MediaProjection consent launch point.

## Important status
This is **Stage 1 starter source**, not a finished live-analysis APK. The current screen-capture consent result is not yet connected to an ImageReader/foreground capture service. Ball recognition, calibrated long-line geometry, and cushion prediction are later implementation stages. The overlay currently reports that analysis is not connected; it does not pretend to detect balls.

The app is a visual companion only. It does not inject into, modify, or automate 8 Ball Pool.

## Build
Open this folder in Android Studio, allow Gradle sync, then select:
Build → Build Bundle(s) / APK(s) → Build APK(s).

Use Android Studio with Android SDK 35 and JDK 17. The generated debug APK is under:
`app/build/outputs/apk/debug/app-debug.apk`

## Device setup
Install the debug APK, open it, grant overlay permission, then enable the floating panel.
