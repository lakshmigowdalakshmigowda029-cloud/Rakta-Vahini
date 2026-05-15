package com.example.raktavahini

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.LocationServices
import java.util.Locale

class DonorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_donor)

        // =========================
        // EDITTEXTS
        // =========================

        val etName =
            findViewById<EditText>(R.id.etName)

        val etBlood =
            findViewById<EditText>(R.id.etBlood)

        val etPhone =
            findViewById<EditText>(R.id.etPhone)

        val etLocation =
            findViewById<EditText>(R.id.etLocation)

        // =========================
        // BUTTONS
        // =========================

        val btnSubmit =
            findViewById<Button>(R.id.btnSubmit)

        val btnLocation =
            findViewById<Button>(R.id.btnLocation)

        val btnProfile =
            findViewById<Button>(R.id.btnProfile)

        val btnCall =
            findViewById<Button>(R.id.btnCall)

        // =========================
        // GET LOCATION
        // =========================

        btnLocation.setOnClickListener {

            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACCESS_FINE_LOCATION
                ) != PackageManager.PERMISSION_GRANTED
            ) {

                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION
                    ),
                    100
                )

                Toast.makeText(
                    this,
                    "Allow location permission",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            val fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(this)

            fusedLocationClient.lastLocation
                .addOnSuccessListener { location ->

                    if (location != null) {

                        val latitude =
                            location.latitude

                        val longitude =
                            location.longitude

                        val geocoder =
                            Geocoder(
                                this,
                                Locale.getDefault()
                            )

                        val addresses =
                            geocoder.getFromLocation(
                                latitude,
                                longitude,
                                1
                            )

                        if (!addresses.isNullOrEmpty()) {

                            val fullAddress =
                                addresses[0].getAddressLine(0)

                            // SHOW ADDRESS

                            etLocation.setText(fullAddress)

                            // OPEN GOOGLE MAPS

                            val mapUri =
                                Uri.parse(
                                    "geo:$latitude,$longitude?q=$fullAddress"
                                )

                            val mapIntent =
                                Intent(
                                    Intent.ACTION_VIEW,
                                    mapUri
                                )

                            mapIntent.setPackage(
                                "com.google.android.apps.maps"
                            )

                            startActivity(mapIntent)
                        }

                    } else {

                        Toast.makeText(
                            this,
                            "Turn ON phone location",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
        }

        // =========================
        // CALL DONOR
        // =========================

        btnCall.setOnClickListener {

            val phone =
                etPhone.text.toString().trim()

            if (phone.isNotEmpty()) {

                val callIntent =
                    Intent(Intent.ACTION_DIAL)

                callIntent.data =
                    Uri.parse("tel:$phone")

                startActivity(callIntent)

            } else {

                Toast.makeText(
                    this,
                    "Enter donor number",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // =========================
        // SUBMIT BUTTON
        // =========================

        btnSubmit.setOnClickListener {

            val name =
                etName.text.toString()

            val blood =
                etBlood.text.toString()

            val phone =
                etPhone.text.toString()

            val location =
                etLocation.text.toString()

            if (name.isNotEmpty() &&
                blood.isNotEmpty() &&
                phone.isNotEmpty() &&
                location.isNotEmpty()
            ) {

                // SAVE DONOR

                val donorData =

                    "Name : $name\n\n" +
                            "Blood Group : $blood\n\n" +
                            "Phone : $phone\n\n" +
                            "Location : $location"

                DonorStorage.donorList.add(donorData)

                Toast.makeText(
                    this,
                    "Donor Saved Successfully",
                    Toast.LENGTH_SHORT
                ).show()

                // MOVE TO HOME PAGE

                startActivity(
                    Intent(
                        this,
                        HomeActivity::class.java
                    )
                )

                finish()

            } else {

                Toast.makeText(
                    this,
                    "Fill all fields",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // =========================
        // PROFILE BUTTON
        // =========================

        btnProfile.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ProfileActivity::class.java
                )
            )
        }
    }
}