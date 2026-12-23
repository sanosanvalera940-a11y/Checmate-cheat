package com.donix.chessmate

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class GameWatcher : AccessibilityService() {

    companion object {
        // список пакетов-целей; пополняется в настройках
        val TARGETS = setOf(
            "com.chess",
            "com.chess.clock",
            "com.lemongames.chess",
            "com.chess.puzzle"
        )
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return
        val pkg = event.packageName?.toString() ?: return
        if (pkg in TARGETS) {
            if (!CaptureService.running) {
                // стартуем захват экрана + оверлей (MediaProjection токен уже сохранён)
                CaptureService.start(this)
                OverlayService.start(this)
            }
        }
    }

    override fun onInterrupt() {}
}
<accessibility-service xmlns:android="http://schemas.android.com/apk/res/android"
    android:accessibilityEventTypes="typeWindowStateChanged"
    android:accessibilityFeedbackType="feedbackGeneric"
    android:accessibilityFlags="flagDefault"
    android:canRetrieveWindowContent="false"
    android:description="@string/acc_desc"/>
