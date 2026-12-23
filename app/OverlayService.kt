package com.donix.chessmate

import android.app.Service
import android.content.Context
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.WindowManager

class OverlayService : Service() {
    companion object {
        var instance: OverlayService? = null
        fun start(ctx: Context) = ctx.startService(Intent(ctx, OverlayService::class.java))
    }

    private lateinit var view: OverlayView
    private var wm: WindowManager? = null

    override fun onCreate() {
        instance = this
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        view = OverlayView(this)
        val lp = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        )
        wm?.addView(view, lp)
    }

    fun showMove(mv: String) {
        // профиль доски: bx, by, size — подставить под конкретный клиент
        view.setMove(mv, BoardProfile.bx, BoardProfile.by, BoardProfile.size)
    }

    override fun onDestroy() { instance = null; wm?.removeView(view); super.onDestroy() }
    override fun onBind(i: Intent?): IBinder? = null
}

object BoardProfile { var bx = 60f; var by = 420f; var size = 960f }
