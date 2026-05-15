package com.example.raktavahini

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Blood Donor Button
        val donorButton = findViewById<Button>(R.id.btnDonor)

        donorButton.setOnClickListener {
            val intent = Intent(this, DonorActivity::class.java)
            startActivity(intent)
        }

        // Emergency Request Button
        val emergencyButton = findViewById<Button>(R.id.btnEmergency)

        emergencyButton.setOnClickListener {
            val intent = Intent(this, EmergencyActivity::class.java)
            startActivity(intent)
        }

        // AI Chatbot Button
        val chatbotButton = findViewById<Button>(R.id.btnChatbot)

        chatbotButton.setOnClickListener {
            val intent = Intent(this, ChatbotActivity::class.java)
            startActivity(intent)
        }
    }
}