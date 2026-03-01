package com.cebrameta.soberania

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View

class VistaPhi(context: Context, attrs: AttributeSet?) : View(context, attrs) {
    private val paint = Paint().apply {
        color = Color.parseColor("#618618") // Color PHI sutil
        style = Paint.Style.STROKE
        strokeWidth = 4f
        isAntiAlias = true
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val width = width.toFloat()
        val height = height.toFloat()
        
        // Dibujo de la Espiral Áurea centrada en el punto de mando
        var cx = width * 0.618f
        var cy = height * 0.618f
        var radius = width * 0.382f
        
        val rectF = RectF()
        for (i in 0..7) {
            rectF.set(cx - radius, cy - radius, cx + radius, cy + radius)
            canvas.drawArc(rectF, (i * 90).toFloat(), 90f, false, paint)
            
            // Ajuste logarítmico de la espiral
            val nextRadius = radius * 0.618f
            radius = nextRadius
        }
    }
}