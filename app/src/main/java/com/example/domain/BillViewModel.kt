package com.example.domain

import android.net.Uri
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class BillViewModel : ViewModel() {
    private val _auditResult = MutableStateFlow<String?>(null)
    val auditResult: StateFlow<String?> = _auditResult.asStateFlow()

    fun setAuditResult(result: String) {
        _auditResult.value = result
    }
    
    fun clearResult() {
        _auditResult.value = null
    }
}
