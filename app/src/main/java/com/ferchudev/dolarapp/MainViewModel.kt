package com.ferchudev.dolarapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _dolares = MutableStateFlow<List<Dolar>>(emptyList())
    val dolares: StateFlow<List<Dolar>> = _dolares

    init {
        viewModelScope.launch {
            try {
                _dolares.value = RetrofitInstance.api.getDolares()
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}