package com.example.appregistro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.appregistro.ui.theme.AppRegistroTheme
import androidx.compose.runtime.saveable.rememberSaveable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppRegistroTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RegistroRapidoScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// Composable parametrizable para campos de texto
@Composable
fun LabelAndField(
    label: String,
    textState: MutableState<String>,
    placeholder: String
) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Text(text = label, style = MaterialTheme.typography.bodyLarge)
        TextField(
            value = textState.value,
            onValueChange = { textState.value = it },
            placeholder = { Text(placeholder) },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

// Composable principal del formulario
@Composable
fun RegistroRapidoScreen(modifier: Modifier = Modifier) {
    val nombre = rememberSaveable { mutableStateOf("") }
    val correo = rememberSaveable { mutableStateOf("") }
    val suscripcion = rememberSaveable { mutableStateOf(false) }
    val resultado = rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Registro Rápido",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LabelAndField("Nombre", nombre, "Ingresa tu nombre")
        LabelAndField("Correo", correo, "ejemplo@correo.com")

        // Switch con icono de suscripción
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Email,
                contentDescription = "Suscribirse",
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Suscribirse al boletín")
            Spacer(modifier = Modifier.weight(1f))
            Switch(
                checked = suscripcion.value,
                onCheckedChange = { suscripcion.value = it }
            )
        }

        // Botón de registro
        Button(
            onClick = {
                resultado.value =
                    "Nombre: ${nombre.value}\nCorreo: ${correo.value}\nSuscripción: ${if (suscripcion.value) "Sí" else "No"}"
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
        ) {
            Text("Registrar")
        }

        // Panel de resultado
        Text(
            text = resultado.value,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE0E0E0))
                .border(1.dp, Color.Gray)
                .padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RegistroRapidoPreview() {
    AppRegistroTheme {
        RegistroRapidoScreen()
    }
}
