package com.example.lab09_idnp3.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(persona: Persona)

    @Update
    suspend fun actualizar(persona: Persona)

    @Delete
    suspend fun eliminar(persona: Persona)

    @Query("SELECT * FROM persona_table ORDER BY nombre ASC")
    fun obtenerTodasPersonas(): Flow<List<Persona>>

    @Query("DELETE FROM persona_table")
    suspend fun eliminarTodas()
}