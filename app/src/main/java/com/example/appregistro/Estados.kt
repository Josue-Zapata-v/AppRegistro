package com.example.appregistro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appregistro.ui.theme.AppRegistroTheme

class ContadorActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppRegistroTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ContadorScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ContadorScreen(modifier: Modifier = Modifier) {
    var contadorRemember by remember { mutableStateOf(0) }
    var contadorRememberSaveable by rememberSaveable { mutableStateOf(0) }

    // Estado para bloquear contadores
    var bloquearContadores by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        Text(
            text = "Comparando estados: remember vs rememberSaveable",
            fontSize = 18.sp,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        // Botón para bloquear/desbloquear contadores
        Button(
            onClick = { bloquearContadores = !bloquearContadores },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107)), // amarillo
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            Text(if (bloquearContadores) "Desbloquear contadores" else "Bloquear contadores")
        }
        // Contadores

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Ephemeral (remember): $contadorRemember", fontSize = 16.sp)
            Button(
                onClick = { contadorRemember++ },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF9C27B0)),
                enabled = !bloquearContadores
            ) {
                Text("+1")
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Persistente (rememberSaveable): $contadorRememberSaveable", fontSize = 16.sp)
            Button(
                onClick = { contadorRememberSaveable++ },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF9C27B0)),
                enabled = !bloquearContadores
            ) {
                Text("+1")
            }
        }

        if (bloquearContadores) {
            Text(
                text = "Los contadores están bloqueados",
                color = Color.Red,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 16.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Icon(
            imageVector = Icons.Default.Refresh,
            contentDescription = "Rotar pantalla",
            tint = Color(0xFFFFEB3B),
            modifier = Modifier.size(48.dp)
        )
        Text(
            text = "Rota la pantalla y observa que contador efímero se reinicia",
            fontSize = 14.sp,
            modifier = Modifier.padding(top = 8.dp),
            color = Color.Gray
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ContadorScreenPreview() {
    AppRegistroTheme {
        ContadorScreen()
    }
}
