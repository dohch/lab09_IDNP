package com.example.lab09_idnp3.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Persona::class], version = 2, exportSchema = false) // ← CAMBIAR de 1 a 2
abstract class PersonaDatabase : RoomDatabase() {
    abstract fun personaDao(): PersonaDao

    companion object {
        @Volatile
        private var INSTANCE: PersonaDatabase? = null

        fun getDatabase(context: Context): PersonaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PersonaDatabase::class.java,
                    "persona_database"
                )
                    .fallbackToDestructiveMigration() // ← AGREGAR esta línea
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}