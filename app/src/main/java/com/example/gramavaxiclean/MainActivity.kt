package com.example.gramavaxiclean

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.cardview.widget.CardView

class MainActivity : BaseActivity() {

    lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // Database

        databaseHelper =
            DatabaseHelper(this)

        // Language Button

        val btnLanguage =
            findViewById<Button>(
                R.id.btnLanguage
            )

        // Button Toggle Only

        btnLanguage.setOnClickListener {

            val currentText =
                btnLanguage.text.toString()

            if (
                currentText.contains("English")
            ) {

                btnLanguage.text =
                    "🌐 ಕನ್ನಡ"

            } else {

                btnLanguage.text =
                    "🌐 English"
            }
        }

        // Analytics

        val txtTotalAnimals =
            findViewById<TextView>(
                R.id.txtTotalAnimals
            )

        val txtVaccines =
            findViewById<TextView>(
                R.id.txtVaccines
            )

        val txtDisease =
            findViewById<TextView>(
                R.id.txtDisease
            )

        val animalCount =
            databaseHelper
                .getAllAnimals()
                .size

        txtTotalAnimals.text =
            animalCount.toString()

        txtVaccines.text = "5"

        txtDisease.text = "2"

        // Cards

        val cardRegister =
            findViewById<CardView>(
                R.id.cardRegister
            )

        val cardAllAnimals =
            findViewById<CardView>(
                R.id.cardAllAnimals
            )

        val cardVaccine =
            findViewById<CardView>(
                R.id.cardVaccine
            )

        val cardDisease =
            findViewById<CardView>(
                R.id.cardDisease
            )

        // Register Animal

        cardRegister.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    RegisterAnimalActivity::class.java
                )
            )
        }

        // All Animals

        cardAllAnimals.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AllAnimalsActivity::class.java
                )
            )
        }

        // Vaccine

        cardVaccine.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    VaccineActivity::class.java
                )
            )
        }

        // Disease

        cardDisease.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    DiseaseActivity::class.java
                )
            )
        }
    }

    // Refresh Dashboard

    override fun onResume() {
        super.onResume()

        val txtTotalAnimals =
            findViewById<TextView>(
                R.id.txtTotalAnimals
            )

        val animalCount =
            databaseHelper
                .getAllAnimals()
                .size

        txtTotalAnimals.text =
            animalCount.toString()
    }
}