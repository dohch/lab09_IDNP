package com.example.lab09_idnp3.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "persona_table")
data class Persona(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val edad: Int,
    val email: String,
    val estadoEmocional: String? = "😊 Feliz" // Campo agregado
)