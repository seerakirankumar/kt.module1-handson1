package com.example.ktmodule1prj1.customviews

import android.content.Context
import android.text.Editable
import android.text.TextWatcher
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.example.ktmodule1prj1.R
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import java.util.regex.Pattern

class ValidatedTextInput @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {

    private val textInputLayout: TextInputLayout
    private val textInputEditText: TextInputEditText
    private var validationPattern: String? = null
    private var errorMessage: String? = null

    init {
        orientation = VERTICAL
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val view = inflater.inflate(R.layout.view_validated_text_input, this, true)

        textInputLayout = view.findViewById(R.id.textInputLayout)
        textInputEditText = view.findViewById(R.id.textInputEditText)

        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.ValidatedTextInput)
        try {
            textInputLayout.hint = typedArray.getString(R.styleable.ValidatedTextInput_hint)
            validationPattern = typedArray.getString(R.styleable.ValidatedTextInput_validationPattern)
            errorMessage = typedArray.getString(R.styleable.ValidatedTextInput_errorMessage)
        } finally {
            typedArray.recycle()
        }

        setupValidation()
    }

    private fun setupValidation() {
        textInputEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                validate()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    fun validate(): Boolean {
        val text = textInputEditText.text.toString()
        return if (validationPattern != null && !Pattern.compile(validationPattern!!).matcher(text).matches()) {
            textInputLayout.error = errorMessage ?: "Invalid input"
            false
        } else {
            textInputLayout.error = null
            true
        }
    }

    fun getText(): String = textInputEditText.text.toString()
}