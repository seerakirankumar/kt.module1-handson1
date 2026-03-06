package com.example.ktmodule1prj1

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ktmodule1prj1.customviews.StylizedButton
import com.example.ktmodule1prj1.customviews.ValidatedTextInput

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val customButton = findViewById<StylizedButton>(R.id.customButton)
        val emailInput = findViewById<ValidatedTextInput>(R.id.emailInput)
        val phoneInput = findViewById<ValidatedTextInput>(R.id.phoneInput)
        val submitButton = findViewById<Button>(R.id.submitButton)

        customButton.setOnClickListener {
            // Demonstrate programmatic change
            customButton.setButtonBackgroundColor(Color.RED)
            Toast.makeText(this, "Button Color Changed!", Toast.LENGTH_SHORT).show()
        }

        submitButton.setOnClickListener {
            val isEmailValid = emailInput.validate()
            val isPhoneValid = phoneInput.validate()

            if (isEmailValid && isPhoneValid) {
                Toast.makeText(this, "Validation Successful!\nEmail: ${emailInput.getText()}\nPhone: ${phoneInput.getText()}", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Please fix the errors", Toast.LENGTH_SHORT).show()
            }
        }
    }
}