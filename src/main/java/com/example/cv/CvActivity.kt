package com.example.cv

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.net.Uri
import androidx.cardview.widget.CardView

class CvActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cv)

        val btnLinkedinCard = findViewById<CardView>(R.id.btnLinkedinCard)

        btnLinkedinCard.setOnClickListener {
            openLink("https://www.linkedin.com/in/devanida-ratna-7b3543297?utm_source=share&utm_campaign=share_via&utm_content=profile&utm_medium=android_app")
        }
    }

    private fun openLink(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }
}