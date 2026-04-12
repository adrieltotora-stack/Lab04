package com.example.lab04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab04.ui.theme.Lab04Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab04Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GameControlPanel()
                }
            }
        }
    }
}

@Composable
fun GameControlPanel(modifier: Modifier = Modifier) {
    var isConnected by rememberSaveable { mutableStateOf(false) }
    var stepCount by rememberSaveable { mutableStateOf(0) }
    var isSessionActive by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Panel de Control",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(24.dp))

        // Estado de conexión Arduino
        Text(
            text = if (isConnected) "🟢 Arduino Conectado" else "🔴 Arduino Desconectado",
            fontSize = 18.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { isConnected = !isConnected }) {
            Text(if (isConnected) "Desconectar" else "Conectar")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Contador de pasos
        Text(text = "Pasos detectados: $stepCount", fontSize = 20.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = { if (isSessionActive) stepCount++ }) {
                Text("+ Paso")
            }
            Button(onClick = { stepCount = 0 }) {
                Text("Reiniciar")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Sesión
        Button(onClick = { isSessionActive = !isSessionActive }) {
            Text(if (isSessionActive) "⏸ Pausar Sesión" else "▶ Iniciar Sesión")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewGameControlPanel() {
    GameControlPanel()
}