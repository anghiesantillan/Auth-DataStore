package com.example.ejercicio2.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.myapp.ui.auth.AuthViewModel

@Composable
fun HomeScreen(viewModel: AuthViewModel) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Hola ${viewModel.userEmail}", style = MaterialTheme.typography.titleLarge)
        Button(onClick = { viewModel.logout() }) {
            Text("Cerrar Sesión")
        }
    }
}