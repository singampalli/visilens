package com.app.visilens10.viewmodel

import android.content.ContentValues.TAG
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.net.URL

class MainViewModel : ViewModel() {

    // Holds the current URL shown in the WebView
    var url by mutableStateOf("http://10.0.2.2:3000/")
        private set

    // Controls the visibility of the URL input dialog
    var isDialogOpen by mutableStateOf(false)
        private set

    // Binds to the input field in the AlertDialog
    var inputUrl by mutableStateOf("")
        private set

    // Optional: Flag to indicate insecure (HTTP) URL
    var isInsecureUrl by mutableStateOf(false)
        private set

    fun openDialog() {
        inputUrl = url // Pre-fill with current URL for convenience
        isDialogOpen = true
    }

    fun closeDialog() {
        isDialogOpen = false
    }

    fun onInputUrlChange(newValue: String) {
        inputUrl = newValue
    }

    fun submitUrl() {
        val sanitized = sanitizeUrl(inputUrl)
        if (isValidUrl(sanitized)) {
            url = sanitized
            isInsecureUrl = sanitized.startsWith("http://")
        }
        closeDialog()
    }

    // Basic validation: checks format and scheme
    private fun isValidUrl(value: String): Boolean {
        return try {
            val parsed = URL(value)
            parsed.protocol in listOf("http", "https")
        } catch (e: Exception) {
            false
        }
    }
    fun refreshWebView() {
        // Trigger recomposition by resetting the URL to itself
        Log.i(TAG, url)
        url = sanitizeUrl(url)
    }
    // Replace localhost with emulator alias
    private fun sanitizeUrl(value: String): String {
        return value.trim().replace("http://localhost", "http://10.0.2.2")
    }
}