package com.example.practical2

import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            view.setPadding(
                bars.left, bars.top, bars.right, bars.bottom
            )
            insets
        }

        val email = findViewById<TextInputEditText>(R.id.email)
        val password = findViewById<TextInputEditText>(R.id.password)

        val emailLayout =
            findViewById<TextInputLayout>(R.id.emailLayout)

        val loginButton =
            findViewById<MaterialButton>(R.id.loginButton)

        loginButton.setOnClickListener {

            val emailText = email.text.toString().trim()

            if (!Patterns.EMAIL_ADDRESS.matcher(emailText).matches()) {

                emailLayout.error = "Enter a valid email"

            } else {

                emailLayout.error = null

                if (password.text.isNullOrBlank()) {

                    password.error = "Enter password"

                } else {

                    Toast.makeText(
                        this,
                        "Form submitted successfully",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}