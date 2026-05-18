package com.example.arogyanidhi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val btnStart = findViewById<Button>(R.id.btnStart)
        val btnHospital = findViewById<Button>(R.id.btnHospital)

        btnStart.setOnClickListener {

            startActivity(Intent(this, QuizActivity::class.java))
        }

        btnHospital.setOnClickListener {

            startActivity(Intent(this, HospitalActivity::class.java))
        }
    }
}