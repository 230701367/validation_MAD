package com.example.validation

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import android.util.Patterns
import com.example.validation.R.id

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val username = findViewById<EditText>(id.username)
        val userid = findViewById<EditText>(id.userid)
        val button = findViewById<Button>(id.validateBtn)

        button.setOnClickListener {

            val name = username.text.toString()
            val id = userid.text.toString()

            // Condition 1: Check empty fields
            if (name.isEmpty() || id.isEmpty()) {
                Toast.makeText(this,
                    "Both fields should not be empty",
                    Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Condition 2: Username should contain alphabets only
            if (!name.matches(Regex("[a-zA-Z]+"))) {
                Toast.makeText(this,
                    "Username should contain only alphabets",
                    Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Condition 3: ID should contain 4 digit numbers
            if (!id.matches(Regex("\\d{4}"))) {
                Toast.makeText(this,
                    "ID must be a 4 digit number",
                    Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this,
                "Validation Successful",
                Toast.LENGTH_SHORT).show()
        }
    }
}