package com.example.gramavaxiclean

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast

class RegisterAnimalActivity : BaseActivity() {

    lateinit var databaseHelper: DatabaseHelper

    lateinit var imgAnimal: ImageView

    private val PICK_IMAGE = 100

    var imageUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_register_animal)

        // Back Button

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        supportActionBar?.title =
            "Register Animal"

        databaseHelper =
            DatabaseHelper(this)

        imgAnimal =
            findViewById(R.id.imgAnimal)

        val btnUpload =
            findViewById<Button>(R.id.btnUpload)

        val etAnimalName =
            findViewById<EditText>(R.id.etAnimalName)

        val etAnimalType =
            findViewById<EditText>(R.id.etAnimalType)

        val etOwnerName =
            findViewById<EditText>(R.id.etOwnerName)

        val etVillage =
            findViewById<EditText>(R.id.etVillage)

        val btnSave =
            findViewById<Button>(R.id.btnSave)

        // Upload Image

        btnUpload.setOnClickListener {

            val gallery =
                Intent(
                    Intent.ACTION_PICK
                )

            gallery.type =
                "image/*"

            startActivityForResult(
                gallery,
                PICK_IMAGE
            )
        }

        // Save Animal

        btnSave.setOnClickListener {

            val name =
                etAnimalName.text.toString()

            val type =
                etAnimalType.text.toString()

            val owner =
                etOwnerName.text.toString()

            val village =
                etVillage.text.toString()

            if (
                name.isEmpty() ||
                type.isEmpty() ||
                owner.isEmpty() ||
                village.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val inserted =
                    databaseHelper.insertAnimal(
                        name,
                        type,
                        owner,
                        village
                    )

                if (inserted) {

                    Toast.makeText(
                        this,
                        "Animal Saved Successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    val intent =
                        Intent(
                            this,
                            AnimalListActivity::class.java
                        )

                    intent.putExtra("name", name)

                    intent.putExtra("type", type)

                    intent.putExtra("owner", owner)

                    intent.putExtra("village", village)

                    startActivity(intent)

                } else {

                    Toast.makeText(
                        this,
                        "Failed to Save",
                        Toast.LENGTH_SHORT
                    ).show()
                }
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

    // Image Picker Result

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {

        super.onActivityResult(
            requestCode,
            resultCode,
            data
        )

        if (
            requestCode == PICK_IMAGE &&
            resultCode == Activity.RESULT_OK &&
            data != null
        ) {

            imageUri =
                data.data

            imgAnimal.setImageURI(imageUri)
        }
    }
}