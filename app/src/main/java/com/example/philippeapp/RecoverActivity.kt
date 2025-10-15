package com.example.philippeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.philippeapp.ui.theme.PhilippeAppTheme

class RecoverActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PhilippeAppTheme {
                Surface {
                    RecoverScreen(
                        onRecover = { email ->
                            if (!email.contains("@")) {
                                simpleDialog(this, "Correo inválido", "Ingresa un correo válido.")
                            } else {
                                simpleDialog(this, "Recuperación", "Correo enviado (simulado).")
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun RecoverScreen(onRecover: (String) -> Unit) {
    var email by remember { mutableStateOf("") }

    Column(Modifier.padding(20.dp)) {
        OutlinedTextField(
            value = email, onValueChange = { email = it },
            label = { Text("Correo") },
            singleLine = true, modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))
        Button(onClick = { onRecover(email.trim()) }, modifier = Modifier.fillMaxWidth()) {
            Text("Recuperar clave")
        }
    }
}
