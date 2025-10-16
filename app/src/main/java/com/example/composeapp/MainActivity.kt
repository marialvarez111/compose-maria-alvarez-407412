package com.example.composeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.composeapp.ui.theme.ComposeAppTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeAppTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var counter by remember { mutableStateOf(0) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        content = { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Texto principal
                Text(
                    text = "Contador",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF512DA8)
                )

                // Valor del contador
                Text(
                    text = "$counter",
                    fontSize = 54.sp,
                    fontWeight = FontWeight.Bold
                )

                // Fila con los botones de sumar y restar
                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(onClick = { counter++ }) {
                        Text(text = "Sumar")
                    }

                    Button(onClick = { if (counter > 0) counter-- }) {
                        Text(text = "Restar")
                    }
                }

                // Ícono (ejemplo tipo "Share")
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "Share",
                        tint = Color.Blue,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(text = "Compartir", fontSize = 18.sp)
                }

                // Imagen
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "Imagen de perfil", fontSize = 20.sp)
                    Spacer(modifier = Modifier.height(10.dp))
                    Image(
                        painter = painterResource(id = R.drawable.ic_launcher_foreground),
                        contentDescription = "Profile Image",
                        modifier = Modifier.size(100.dp)
                    )
                }
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun MainPreview() {
    ComposeAppTheme {
        MainScreen()
    }
}
