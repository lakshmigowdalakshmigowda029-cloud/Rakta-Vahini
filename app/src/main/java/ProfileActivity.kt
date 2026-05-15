package com.example.raktavahini

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val listView =
            findViewById<ListView>(R.id.listView)

        val adapter =
            ArrayAdapter(
                this,
                android.R.layout.simple_list_item_1,
                DonorStorage.donorList
            )

        listView.adapter = adapter
    }
}