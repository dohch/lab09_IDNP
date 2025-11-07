package com.example.lab09_idnp3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.lab09_idnp3.data.Persona
import com.example.lab09_idnp3.ui.theme.Lab09IDNP3Theme
import com.example.lab09_idnp3.viewmodel.PersonaViewModel

class MainActivity : ComponentActivity() {
    private val personaViewModel: PersonaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab09IDNP3Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFE3F2FD)
                ) {
                    PersonaApp(personaViewModel)
                }
            }
        }
    }
}

// Lista de emociones disponibles
val emociones = listOf(
    "😊 Feliz",
    "😢 Triste",
    "😠 Enojado",
    "😴 Cansado",
    "😳 Sorprendido",
    "😍 Enamorado",
    "😎 Relajado",
    "🤔 Pensativo",
    "😰 Ansioso",
    "🤩 Emocionado"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonaApp(viewModel: PersonaViewModel) {
    var mostrarDialogo by remember { mutableStateOf(false) }
    val personas by viewModel.todasLasPersonas.collectAsStateWithLifecycle(initialValue = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Registro de Personas",
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1976D2)
                ),
                actions = {
                    IconButton(
                        onClick = { viewModel.eliminarTodas() },
                        modifier = Modifier
                            .background(
                                color = Color(0xFFD32F2F),
                                shape = CircleShape
                            )
                            .padding(4.dp)
                    ) {
                        Icon(
                            Icons.Default.Delete,
                            "Eliminar todas",
                            tint = Color.White
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { mostrarDialogo = true },
                containerColor = Color(0xFF1976D2)
            ) {
                Icon(
                    Icons.Default.Add,
                    "Agregar persona",
                    tint = Color.White
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFE3F2FD))
                .padding(paddingValues)
        ) {
            PersonaList(
                personas = personas,
                onEliminar = { viewModel.eliminarPersona(it) },
                modifier = Modifier.fillMaxSize()
            )
        }

        if (mostrarDialogo) {
            AgregarPersonaDialog(
                onDismiss = { mostrarDialogo = false },
                onConfirm = { persona ->
                    viewModel.insertarPersona(persona)
                    mostrarDialogo = false
                }
            )
        }
    }
}

@Composable
fun PersonaList(
    personas: List<Persona>,
    onEliminar: (Persona) -> Unit,
    modifier: Modifier = Modifier
) {
    if (personas.isEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Sin personas",
                    tint = Color(0xFF546E7A),
                    modifier = Modifier.size(64.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "No hay personas registradas",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color(0xFF546E7A)
                )
                Text(
                    text = "Presiona + para agregar",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF546E7A)
                )
            }
        }
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(personas, key = { it.id }) { persona ->
                PersonaItem(
                    persona = persona,
                    onEliminar = { onEliminar(persona) }
                )
            }
        }
    }
}

@Composable
fun PersonaItem(
    persona: Persona,
    onEliminar: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF5F5F5)
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .background(
                            color = Color(0xFF1976D2),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = "Persona",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = persona.nombre,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color(0xFF212121),
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "🎂 ${persona.edad} años",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF1976D2)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "✉️ ${persona.email}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF1976D2)
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "😊",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${persona.estadoEmocional ?: "😊 Feliz"}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF757575)
                        )
                    }
                }
            }

            IconButton(
                onClick = onEliminar,
                modifier = Modifier
                    .background(
                        color = Color(0xFFD32F2F),
                        shape = CircleShape
                    )
            ) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Eliminar",
                    tint = Color.White
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgregarPersonaDialog(
    onDismiss: () -> Unit,
    onConfirm: (Persona) -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var estadoEmocional by remember { mutableStateOf(emociones[0]) }
    var expanded by remember { mutableStateOf(false) }
    var errorNombre by remember { mutableStateOf(false) }
    var errorEmail by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Agregar persona",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Agregar Persona")
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = {
                        nombre = it
                        errorNombre = it.isBlank()
                    },
                    label = { Text("Nombre completo") },
                    isError = errorNombre,
                    supportingText = if (errorNombre) {
                        { Text("El nombre es requerido") }
                    } else null,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = edad,
                    onValueChange = { edad = it.filter { char -> char.isDigit() } },
                    label = { Text("Edad") },
                    supportingText = { Text("Solo números") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                        errorEmail = it.isNotBlank() && !it.contains("@")
                    },
                    label = { Text("Email") },
                    isError = errorEmail,
                    supportingText = if (errorEmail) {
                        { Text("Email inválido") }
                    } else null,
                    modifier = Modifier.fillMaxWidth()
                )

                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(bottom = 4.dp)
                    ) {
                        Text(
                            text = "😊",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Estado Emocional",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }

                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded }
                    ) {
                        OutlinedTextField(
                            value = estadoEmocional,
                            onValueChange = {},
                            readOnly = true,
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                            },
                            colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor()
                        )

                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            emociones.forEach { emocion ->
                                DropdownMenuItem(
                                    text = {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = emocion.substring(0, 2),
                                                style = MaterialTheme.typography.bodyLarge
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = emocion.substring(2),
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                        }
                                    },
                                    onClick = {
                                        estadoEmocional = emocion
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (nombre.isNotBlank() && email.isNotBlank() && !errorEmail) {
                        val persona = Persona(
                            nombre = nombre,
                            edad = edad.toIntOrNull() ?: 0,
                            email = email,
                            estadoEmocional = estadoEmocional
                        )
                        onConfirm(persona)
                    } else {
                        errorNombre = nombre.isBlank()
                        errorEmail = email.isBlank() || !email.contains("@")
                    }
                }
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}