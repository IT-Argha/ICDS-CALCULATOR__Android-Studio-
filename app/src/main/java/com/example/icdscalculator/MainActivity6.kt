package com.example.icdscalculator

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class MainActivity6 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main6)

        Handler(Looper.getMainLooper()).postDelayed({
            val isLoggedIn = getSharedPreferences("login", MODE_PRIVATE).getBoolean("flag", false)
            val destination = if (isLoggedIn) MainActivity::class.java else MainActivity5::class.java
            startActivity(Intent(this, destination))
            finish()
        }, 5000)
    }
}
