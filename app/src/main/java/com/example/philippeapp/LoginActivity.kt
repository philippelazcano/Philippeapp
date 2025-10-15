package com.example.philippeapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.philippeapp.ui.theme.PhilippeAppTheme

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PhilippeAppTheme {
                Surface {
                    LoginScreen(
                        onLogin = { email, pass ->
                            if (email.isBlank() || pass.isBlank()) {
                                simpleDialog(
                                    this,
                                    "Campos incompletos",
                                    "Completa correo y contraseña."
                                )
                            } else {
                                simpleDialog(
                                    this,
                                    "Inicio de sesión",
                                    "Conectando a Philippe APP (simulado)."
                                )
                            }
                        },
                        onGoRegister = {
                            startActivity(Intent(this, RegisterActivity::class.java))
                        },
                        onGoRecover = {
                            startActivity(Intent(this, RecoverActivity::class.java))
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun LoginScreen(
    onLogin: (String, String) -> Unit,
    onGoRegister: () -> Unit,
    onGoRecover: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ---------- LOGO ARRIBA ----------
        Image(
            painter = painterResource(id = R.drawable.philippe),
            contentDescription = "Logo Philippe",
            modifier = Modifier
                .size(120.dp)
                .padding(top = 40.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Bienvenido a Philippe APP",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(32.dp))

        // ---------- CAMPOS ----------
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        // ---------- BOTONES ----------
        Button(
            onClick = { onLogin(email.trim(), pass.trim()) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Iniciar sesión")
        }

        Spacer(Modifier.height(12.dp))

        OutlinedButton(
            onClick = onGoRegister,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Crear cuenta")
        }

        TextButton(
            onClick = onGoRecover,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("¿Olvidaste tu contraseña?")
        }
    }
}
