package com.example.gramavaxiclean

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(
        context,
        "AnimalDB",
        null,
        1
    ) {

    override fun onCreate(db: SQLiteDatabase?) {

        val createTable =

            "CREATE TABLE animals (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT," +
                    "type TEXT," +
                    "owner TEXT," +
                    "village TEXT)"

        db?.execSQL(createTable)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {

        db?.execSQL(
            "DROP TABLE IF EXISTS animals"
        )

        onCreate(db)
    }

    // Insert Animal

    fun insertAnimal(
        name: String,
        type: String,
        owner: String,
        village: String
    ): Boolean {

        val db =
            writableDatabase

        val values =
            ContentValues()

        values.put("name", name)

        values.put("type", type)

        values.put("owner", owner)

        values.put("village", village)

        val result =
            db.insert(
                "animals",
                null,
                values
            )

        db.close()

        return result != -1L
    }

    // Get All Animals

    fun getAllAnimals(): ArrayList<Animal> {

        val animalList =
            ArrayList<Animal>()

        val db =
            readableDatabase

        val query =
            "SELECT * FROM animals"

        val cursor =
            db.rawQuery(query, null)

        if (cursor.moveToFirst()) {

            do {

                val name =
                    cursor.getString(
                        cursor.getColumnIndexOrThrow(
                            "name"
                        )
                    )

                val type =
                    cursor.getString(
                        cursor.getColumnIndexOrThrow(
                            "type"
                        )
                    )

                val owner =
                    cursor.getString(
                        cursor.getColumnIndexOrThrow(
                            "owner"
                        )
                    )

                val village =
                    cursor.getString(
                        cursor.getColumnIndexOrThrow(
                            "village"
                        )
                    )

                val animal =
                    Animal(
                        name,
                        type,
                        owner,
                        village
                    )

                animalList.add(animal)

            } while (cursor.moveToNext())
        }

        cursor.close()

        db.close()

        return animalList
    }
}