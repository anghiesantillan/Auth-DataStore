package com.example.ejercicio2.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapp.data.SessionManager
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val auth: FirebaseAuth,
    private val sessionManager: SessionManager
) : ViewModel() {

    // null = cargando, true = dentro, false = fuera
    private val _isLoggedIn = MutableStateFlow<Boolean?>(null)
    val isLoggedIn: StateFlow<Boolean?> = _isLoggedIn

    val userEmail: String? get() = auth.currentUser?.email

    init {
        // Al iniciar, escuchamos el DataStore
        viewModelScope.launch {
            sessionManager.isUserLoggedIn.collect { value ->
                _isLoggedIn.value = value
            }
        }
    }

    fun authAction(email: String, pass: String, isRegister: Boolean) {
        val task = if (isRegister) {
            auth.createUserWithEmailAndPassword(email, pass)
        } else {
            auth.signInWithEmailAndPassword(email, pass)
        }

        task.addOnCompleteListener { result ->
            if (result.isSuccessful) {
                viewModelScope.launch { sessionManager.saveSession(true) }
            } else {
                // Aquí podrías manejar errores con un StateFlow de mensajes
            }
        }
    }

    fun logout() {
        auth.signOut()
        viewModelScope.launch {
            sessionManager.clearSession()
        }
    }
}