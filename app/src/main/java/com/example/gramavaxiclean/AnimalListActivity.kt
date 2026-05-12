package com.example.gramavaxiclean

import android.os.Bundle
import android.view.MenuItem
import android.widget.TextView

class AnimalListActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_animal_list)

        // Back Button

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        supportActionBar?.title =
            "Animal Details"

        val tvAnimal =
            findViewById<TextView>(R.id.txtAnimalInfo)

        val name =
            intent.getStringExtra("name")

        val type =
            intent.getStringExtra("type")

        val owner =
            intent.getStringExtra("owner")

        val village =
            intent.getStringExtra("village")

        tvAnimal.text =

            "Animal Name: $name\n\n" +

                    "Animal Type: $type\n\n" +

                    "Owner Name: $owner\n\n" +

                    "Village: $village"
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