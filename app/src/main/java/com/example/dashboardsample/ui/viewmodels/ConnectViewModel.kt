package com.example.dashboardsample.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ConnectViewModel : ViewModel() {
    private val _ipAddress = MutableStateFlow("")
    val ipAddress: StateFlow<String> = _ipAddress.asStateFlow()

    private val _isConnecting = MutableStateFlow(false)
    val isConnecting: StateFlow<Boolean> = _isConnecting.asStateFlow()

    private val _connectionError = MutableStateFlow<String?>(null)
    val connectionError: StateFlow<String?> = _connectionError.asStateFlow()

    private val _isConnected = MutableStateFlow(false)
    val isConnected: StateFlow<Boolean> = _isConnected.asStateFlow()

    fun onIpAddressChange(newIp: String) {
        _ipAddress.value = newIp
        _connectionError.value = null
    }

    fun connect() {
        if (!isValidIp(_ipAddress.value)) {
            _connectionError.value = "Invalid IP Address format"
            return
        }

        viewModelScope.launch {
            _isConnecting.value = true
            _connectionError.value = null
            
            // Simulate ping delay
            delay(1500)
            
            // Simulate success for any valid-ish IP for this demo
            // In a real app, you'd use a Ping utility or socket connection
            _isConnecting.value = false
            _isConnected.value = true
        }
    }

    private fun isValidIp(ip: String): Boolean {
        val pattern = "^((25[0-5]|(2[0-4]|1\\d|[1-9]|)\\d)\\.?\\b){4}$".toRegex()
        return pattern.matches(ip)
    }
}
