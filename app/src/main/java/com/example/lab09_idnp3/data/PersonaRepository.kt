package com.example.lab09_idnp3.data

import kotlinx.coroutines.flow.Flow

class PersonaRepository(private val personaDao: PersonaDao) {
    val todasLasPersonas: Flow<List<Persona>> = personaDao.obtenerTodasPersonas()

    suspend fun insertar(persona: Persona) {
        personaDao.insertar(persona)
    }

    suspend fun actualizar(persona: Persona) {
        personaDao.actualizar(persona)
    }

    suspend fun eliminar(persona: Persona) {
        personaDao.eliminar(persona)
    }

    suspend fun eliminarTodas() {
        personaDao.eliminarTodas()
    }
}