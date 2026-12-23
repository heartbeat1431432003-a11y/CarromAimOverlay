package com.example.carromaim

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View
import kotlin.math.min

class SampleCarromBoardView(context: Context) : View(context) {

    private val boardPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(222, 184, 135)
    }

    private val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(92, 51, 23)
        strokeWidth = 24f
        style = Paint.Style.STROKE
    }

    private val pocketPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.BLACK
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val size = min(width, height).toFloat() - 64f
        if (size <= 0f) return

        val left = (width - size) / 2f
        val top = (height - size) / 2f
        val right = left + size
        val bottom = top + size

        canvas.drawRect(left, top, right, bottom, boardPaint)
        canvas.drawRect(left, top, right, bottom, borderPaint)

        val r = size * 0.045f
        val pad = size * 0.06f
        canvas.drawCircle(left + pad, top + pad, r, pocketPaint)
        canvas.drawCircle(right - pad, top + pad, r, pocketPaint)
        canvas.drawCircle(left + pad, bottom - pad, r, pocketPaint)
        canvas.drawCircle(right - pad, bottom - pad, r, pocketPaint)
    }
}
