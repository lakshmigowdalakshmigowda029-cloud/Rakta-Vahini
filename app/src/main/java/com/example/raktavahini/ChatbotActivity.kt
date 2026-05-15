package com.example.raktavahini

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ChatbotActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chatbot)

        val tvChat = findViewById<TextView>(R.id.tvChat)
        val etMessage = findViewById<EditText>(R.id.etMessage)
        val btnSend = findViewById<Button>(R.id.btnSend)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        btnSend.setOnClickListener {

            val userMessage = etMessage.text.toString()

            if (userMessage.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter message",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                tvChat.text =
                    "You: $userMessage\n\nAI: Nearby donors will contact you soon."

                etMessage.setText("")
            }
        }

        btnLogout.setOnClickListener {

            Toast.makeText(
                this,
                "Logged Out",
                Toast.LENGTH_SHORT
            ).show()

            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)

            finish()
        }
    }
}