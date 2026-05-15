package com.example.raktavahini

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val tvData =
            findViewById<TextView>(R.id.tvData)

        val name = intent.getStringExtra("name")
        val blood = intent.getStringExtra("blood")
        val phone = intent.getStringExtra("phone")
        val location = intent.getStringExtra("location")

        tvData.text =

            "Name : $name\n\n" +
                    "Blood Group : $blood\n\n" +
                    "Phone : $phone\n\n" +
                    "Location : $location"
    }
}