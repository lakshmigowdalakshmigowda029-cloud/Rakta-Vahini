package com.example.raktavahini

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SuccessActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        val tvDetails = findViewById<TextView>(R.id.tvDetails)

        val sharedPreferences = getSharedPreferences("DonorData", MODE_PRIVATE)

        val name = sharedPreferences.getString("name", "")
        val blood = sharedPreferences.getString("blood", "")
        val phone = sharedPreferences.getString("phone", "")
        val location = sharedPreferences.getString("location", "")

        tvDetails.text =
            "Name: $name\nBlood Group: $blood\nPhone: $phone\nLocation: $location"
    }
}