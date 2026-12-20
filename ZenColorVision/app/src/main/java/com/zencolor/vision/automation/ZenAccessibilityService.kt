package com.zencolor.vision.automation

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent

/**
 * خدمة النقر. لا تنفذ أي نقرات من تلقاء نفسها في هذه النسخة.
 * لاحقاً سيستدعيها SmartTapEngine بعد التحقق من نقطة آمنة.
 */
class ZenAccessibilityService : AccessibilityService() {

    override fun onServiceConnected() {
        super.onServiceConnected()
        instance = this
        isEnabled = true
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) = Unit

    override fun onInterrupt() = Unit

    override fun onDestroy() {
        if (instance === this) instance = null
        isEnabled = false
        super.onDestroy()
    }

    fun tap(x: Float, y: Float, durationMs: Long = 70L, onComplete: ((Boolean) -> Unit)? = null) {
        val path = Path().apply { moveTo(x, y) }
        val stroke = GestureDescription.StrokeDescription(path, 0, durationMs)
        val gesture = GestureDescription.Builder().addStroke(stroke).build()

        val accepted = dispatchGesture(gesture, object : GestureResultCallback() {
            override fun onCompleted(gestureDescription: GestureDescription?) {
                onComplete?.invoke(true)
            }

            override fun onCancelled(gestureDescription: GestureDescription?) {
                onComplete?.invoke(false)
            }
        }, Handler(Looper.getMainLooper()))

        if (!accepted) onComplete?.invoke(false)
    }

    companion object {
        @Volatile var isEnabled: Boolean = false
            private set

        @Volatile private var instance: ZenAccessibilityService? = null

        fun requestStart() {
            // سيتم ربطها بمحرك الرؤية في مرحلة لاحقة.
        }

        fun requestStop() {
            // نقطة إيقاف مركزية للمحرك في المرحلة اللاحقة.
        }

        fun tapAt(x: Float, y: Float, callback: ((Boolean) -> Unit)? = null) {
            instance?.tap(x, y, onComplete = callback)
        }
    }
}
