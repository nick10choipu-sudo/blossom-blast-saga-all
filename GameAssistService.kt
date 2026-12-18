package com.blossomblast.ai

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.view.accessibility.AccessibilityEvent

/** Accessibility foundation. It does not perform automatic game actions. */
class GameAssistService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Board recognition and the validated solver are not part of this starter version.
    }

    override fun onInterrupt() = Unit

    /** Available for a future, explicitly user-approved action flow. */
    fun tapAt(x: Float, y: Float, durationMs: Long = 80L, done: (() -> Unit)? = null) {
        if (durationMs <= 0L) return
        val path = Path().apply { moveTo(x, y) }
        val stroke = GestureDescription.StrokeDescription(path, 0L, durationMs)
        val gesture = GestureDescription.Builder().addStroke(stroke).build()
        dispatchGesture(gesture, object : GestureResultCallback() {
            override fun onCompleted(gestureDescription: GestureDescription?) {
                done?.invoke()
            }

            override fun onCancelled(gestureDescription: GestureDescription?) {
                // No follow-up action when Android cancels the gesture.
            }
        }, null)
    }
}
