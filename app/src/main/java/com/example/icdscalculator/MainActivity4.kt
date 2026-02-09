package com.example.icdscalculator

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity4 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main4)

        findViewById<android.widget.Button>(R.id.backbtn).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
    }
}
