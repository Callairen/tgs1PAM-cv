package com.example.cv

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnViewCV = findViewById<Button>(R.id.btnViewCV)

        btnViewCV.setOnClickListener {
            val intent = Intent(this, CvActivity::class.java)
            startActivity(intent)
        }
    }
}