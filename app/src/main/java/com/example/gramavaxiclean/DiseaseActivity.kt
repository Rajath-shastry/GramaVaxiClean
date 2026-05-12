package com.example.gramavaxiclean

import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class DiseaseActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_disease)

        // Back Button

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        supportActionBar?.title =
            "Disease Report"

        val diseaseName =
            findViewById<EditText>(R.id.etDiseaseName)

        val animalAffected =
            findViewById<EditText>(R.id.etAnimalAffected)

        val villageName =
            findViewById<EditText>(R.id.etVillageName)

        val submitButton =
            findViewById<Button>(R.id.btnSubmitDisease)

        submitButton.setOnClickListener {

            val disease =
                diseaseName.text.toString()

            val animal =
                animalAffected.text.toString()

            val village =
                villageName.text.toString()

            if (
                disease.isEmpty() ||
                animal.isEmpty() ||
                village.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                Toast.makeText(
                    this,
                    "Disease Report Submitted",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    // Back Arrow Click

    override fun onOptionsItemSelected(
        item: MenuItem
    ): Boolean {

        return when (item.itemId) {

            android.R.id.home -> {

                finish()

                true
            }

            else ->
                super.onOptionsItemSelected(item)
        }
    }
}