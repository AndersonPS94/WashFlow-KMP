package com.teamkoders.washflow.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class AuthUiState {
    object Idle : AuthUiState()
    object Loading : AuthUiState()
    object Success : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}

class AuthViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun login(email: String, pass: String) {
        if (!validateEmail(email)) {
            _uiState.value = AuthUiState.Error("E-mail inválido")
            return
        }
        if (pass.length < 6) {
            _uiState.value = AuthUiState.Error("A senha deve ter pelo menos 6 caracteres")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            kotlinx.coroutines.delay(1000)
            _uiState.value = AuthUiState.Success
        }
    }

    fun signUp(name: String, email: String, pass: String, confirmPass: String) {
        if (name.isBlank()) {
            _uiState.value = AuthUiState.Error("Nome é obrigatório")
            return
        }
        if (!validateEmail(email)) {
            _uiState.value = AuthUiState.Error("E-mail inválido")
            return
        }
        if (pass != confirmPass) {
            _uiState.value = AuthUiState.Error("As senhas não coincidem")
            return
        }
        if (pass.length < 6) {
            _uiState.value = AuthUiState.Error("A senha deve ter pelo menos 6 caracteres")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            kotlinx.coroutines.delay(1000)
            _uiState.value = AuthUiState.Success
        }
    }

    fun recoverPassword(email: String) {
        if (!validateEmail(email)) {
            _uiState.value = AuthUiState.Error("E-mail inválido")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            kotlinx.coroutines.delay(1000)
            _uiState.value = AuthUiState.Success
        }
    }

    fun clearState() {
        _uiState.value = AuthUiState.Idle
    }

    private fun validateEmail(email: String): Boolean {
        val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}\$".toRegex()
        return email.matches(emailRegex)
    }
}
