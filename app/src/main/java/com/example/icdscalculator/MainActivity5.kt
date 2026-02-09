package com.example.icdscalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity5 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main5)

        val logbtn = findViewById<Button>(R.id.logbtn)
        val pass = findViewById<EditText>(R.id.pass)

        logbtn.setOnClickListener {
            val isValidPassword = pass.text.toString() in setOf("2345678", "9051158759")
            if (isValidPassword) {
                getSharedPreferences("login", MODE_PRIVATE)
                    .edit()
                    .putBoolean("flag", true)
                    .apply()

                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                Toast.makeText(applicationContext, "Wrong Password", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
