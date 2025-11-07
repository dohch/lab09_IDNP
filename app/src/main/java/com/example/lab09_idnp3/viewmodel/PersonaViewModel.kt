package com.example.lab09_idnp3.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab09_idnp3.data.Persona
import com.example.lab09_idnp3.data.PersonaDatabase
import com.example.lab09_idnp3.data.PersonaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class PersonaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: PersonaRepository
    val todasLasPersonas: Flow<List<Persona>>

    init {
        val personaDao = PersonaDatabase.getDatabase(application).personaDao()
        repository = PersonaRepository(personaDao)
        todasLasPersonas = repository.todasLasPersonas
    }

    fun insertarPersona(persona: Persona) = viewModelScope.launch {
        repository.insertar(persona)
    }

    fun actualizarPersona(persona: Persona) = viewModelScope.launch {
        repository.actualizar(persona)
    }

    fun eliminarPersona(persona: Persona) = viewModelScope.launch {
        repository.eliminar(persona)
    }

    fun eliminarTodas() = viewModelScope.launch {
        repository.eliminarTodas()
    }
}
