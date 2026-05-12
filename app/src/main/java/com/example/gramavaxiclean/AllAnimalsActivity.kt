package com.example.gramavaxiclean

import android.os.Bundle
import android.view.MenuItem
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AllAnimalsActivity : BaseActivity() {

    lateinit var recyclerAnimals: RecyclerView

    lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_all_animals
        )

        // Back Button

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        supportActionBar?.title =
            "All Registered Animals"

        recyclerAnimals =
            findViewById(R.id.recyclerAnimals)

        databaseHelper =
            DatabaseHelper(this)

        val animalList =
            databaseHelper.getAllAnimals()

        val adapter =
            AnimalAdapter(animalList)

        recyclerAnimals.layoutManager =
            LinearLayoutManager(this)

        recyclerAnimals.adapter =
            adapter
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