package com.example.gramavaxiclean

import android.os.Bundle
import android.view.MenuItem

class VaccineActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_vaccine)

        // Back Button

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        supportActionBar?.title =
            "Vaccination Alerts"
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