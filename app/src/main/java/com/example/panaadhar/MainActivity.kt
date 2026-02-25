package com.example.panaadhar

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etPan = findViewById<EditText>(R.id.etPan)
        val etPincode = findViewById<EditText>(R.id.etPincode)
        val btnValidate = findViewById<Button>(R.id.btnValidate)

        btnValidate.setOnClickListener {

            val pan = etPan.text.toString().trim()
            val pincode = etPincode.text.toString().trim()

            // 1. Check empty fields
            if (pan.isEmpty() || pincode.isEmpty()) {
                Toast.makeText(this, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 2. Validate PAN (Alphanumeric and exactly 10 characters)
            val panRegex = Regex("^[A-Za-z0-9]{10}$")
            if (!panRegex.matches(pan)) {
                Toast.makeText(this, "Invalid PAN Number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 3. Validate Pincode (Only 6 digits)
            val pinRegex = Regex("^[0-9]{6}$")
            if (!pinRegex.matches(pincode)) {
                Toast.makeText(this, "Invalid Pincode", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Validation Successful!", Toast.LENGTH_SHORT).show()
        }
    }
}