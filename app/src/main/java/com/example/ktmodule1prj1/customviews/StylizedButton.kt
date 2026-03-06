package com.example.ktmodule1prj1.customviews

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatButton
import com.example.ktmodule1prj1.R

class StylizedButton @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = androidx.appcompat.R.attr.buttonStyle
) : AppCompatButton(context, attrs, defStyleAttr) {

    private var cornerRadius: Float = 0f
    private var bgColor: Int = Color.BLUE
    private var buttonText: String? = null

    init {
        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.StylizedButton)
        try {
            cornerRadius = typedArray.getDimension(R.styleable.StylizedButton_buttonCornerRadius, 0f)
            bgColor = typedArray.getColor(R.styleable.StylizedButton_buttonBackgroundColor, Color.BLUE)
            buttonText = typedArray.getString(R.styleable.StylizedButton_buttonText)
        } finally {
            typedArray.recycle()
        }

        applyStyles()
    }

    private fun applyStyles() {
        val shape = GradientDrawable()
        shape.cornerRadius = cornerRadius
        shape.setColor(bgColor)
        background = shape
        text = buttonText
    }

    fun setButtonBackgroundColor(color: Int) {
        bgColor = color
        applyStyles()
    }

    fun setCornerRadius(radius: Float) {
        cornerRadius = radius
        applyStyles()
    }
}