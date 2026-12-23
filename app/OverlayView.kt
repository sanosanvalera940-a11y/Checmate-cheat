package com.donix.chessmate

import android.content.Context
import android.graphics.*
import android.view.View

class OverlayView(ctx: Context) : View(ctx) {
    private var x1 = 0f; private var y1 = 0f; private var x2 = 0f; private var y2 = 0f
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = 0xCC00FF66.toInt(); strokeWidth = 16f; style = Paint.Style.STROKE; strokeCap = Paint.Cap.ROUND
    }
    private val head = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xCC00FF66.toInt(); style = Paint.Style.FILL }

    fun setMove(move: String, bx: Float, by: Float, size: Float) {
        val cell = size / 8f
        val fc = move[0] - 'a'; val fr = 8 - (move[1] - '0')
        val tc = move[2] - 'a'; val tr = 8 - (move[3] - '0')
        x1 = bx + (fc + 0.5f) * cell; y1 = by + (fr + 0.5f) * cell
        x2 = bx + (tc + 0.5f) * cell; y2 = by + (tr + 0.5f) * cell
        invalidate()
    }

    override fun onDraw(c: Canvas) {
        if (x1 == 0f && y1 == 0f) return
        c.drawLine(x1, y1, x2, y2, paint)
        val ang = Math.atan2((y2 - y1).toDouble(), (x2 - x1).toDouble())
        val len = 40f
        val a1 = ang + Math.PI * 0.8; val a2 = ang - Math.PI * 0.8
        val path = Path().apply {
            moveTo(x2, y2)
            lineTo(x2 + (len * Math.cos(a1)).toFloat(), y2 + (len * Math.sin(a1)).toFloat())
            lineTo(x2 + (len * Math.cos(a2)).toFloat(), y2 + (len * Math.sin(a2)).toFloat())
            close()
        }
        c.drawPath(path, head)
    }
}
