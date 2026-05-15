package com.example.raktavahini

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EmergencyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_emergency)

        val etPhone =
            findViewById<EditText>(R.id.etPhone)

        val btnCall =
            findViewById<Button>(R.id.btnCall)

        val btnRequest =
            findViewById<Button>(R.id.btnRequest)

        // =========================
        // CALL DONOR BUTTON
        // =========================

        btnCall.setOnClickListener {

            val phone =
                etPhone.text.toString().trim()

            if (phone.isNotEmpty()) {

                val intent =
                    Intent(Intent.ACTION_DIAL)

                intent.data =
                    Uri.parse("tel:$phone")

                startActivity(intent)

            } else {

                Toast.makeText(
                    this,
                    "Enter donor phone number",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // =========================
        // REQUEST BUTTON
        // =========================

        btnRequest.setOnClickListener {

            Toast.makeText(
                this,
                "Blood Request Sent",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}