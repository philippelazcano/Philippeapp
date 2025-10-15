package com.example.philippeapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.philippeapp.ui.theme.PhilippeAppTheme

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PhilippeAppTheme {
                SplashScreen()
            }
        }

        // Transición automática al Login después de 1.8 segundos
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }, 1800)
    }
}

@Composable
fun SplashScreen() {
    // Fondo claro y logo centrado
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8EAF6)), // Azul muy claro
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            // Logo Philippe
            Image(
                painter = painterResource(id = R.drawable.philippe),
                contentDescription = "Logo Philippe",
                modifier = Modifier
                    .size(160.dp)
                    .padding(bottom = 24.dp),
                contentScale = ContentScale.Fit
            )

            // Texto Philippe APP
            Text(
                text = "Philippe APP",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32) // Verde elegante
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Cargando...",
                fontSize = 16.sp,
                color = Color(0xFF424242)
            )
        }
    }
}

