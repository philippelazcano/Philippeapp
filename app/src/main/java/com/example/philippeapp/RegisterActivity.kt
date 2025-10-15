package com.example.philippeapp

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

class RegisterActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PhilippeAppTheme {
                Surface {
                    RegisterScreen(
                        onRegister = { email, pass ->
                            if (email.contains("@") && pass.length >= 6) {
                                simpleDialog(this, "Registro", "Usuario registrado correctamente en Philippe APP.")
                            } else {
                                simpleDialog(this, "Datos inválidos", "Correo válido y clave de al menos 6 caracteres.")
                            }
                        },
                        onGoLogin = { finish() }
                    )
                }
            }
        }
    }
}

@Composable
fun RegisterScreen(
    onRegister: (String, String) -> Unit,
    onGoLogin: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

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
            text = "Crear cuenta en Philippe APP",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(32.dp))
        // ---------------------------------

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
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(20.dp))
        Button(
            onClick = { onRegister(email.trim(), pass.trim()) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar")
        }
        TextButton(onClick = onGoLogin, modifier = Modifier.fillMaxWidth()) {
            Text("¿Ya tienes cuenta? Inicia sesión")
        }
    }
}

