package com.example.icdscalculator

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<android.widget.Button>(R.id.button1).setOnClickListener {
            startActivity(Intent(this, MainActivity2::class.java))
        }

        findViewById<android.widget.Button>(R.id.button2).setOnClickListener {
            startActivity(Intent(this, MainActivity3::class.java))
        }

        findViewById<android.widget.Button>(R.id.button3).setOnClickListener {
            startActivity(Intent(this, MainActivity4::class.java))
        }
    }
}
