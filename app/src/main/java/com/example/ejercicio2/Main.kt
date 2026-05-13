package com.example.ejercicio2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.myapp.data.SessionManager
import com.example.myapp.navigation.NavGraph
import com.example.myapp.ui.auth.AuthViewModel
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicialización manual de dependencias
        val auth = FirebaseAuth.getInstance()
        val sessionManager = SessionManager(this)
        val viewModel = AuthViewModel(auth, sessionManager)

        setContent {
            NavGraph(viewModel)
        }
    }
}