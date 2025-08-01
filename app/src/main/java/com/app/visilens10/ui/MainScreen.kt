package com.app.visilens10.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.app.visilens10.ui.components.WebViewComponent
import com.app.visilens10.viewmodel.MainViewModel

@Composable
fun MainScreen(viewModel: MainViewModel = viewModel()) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Simple WebView") },
                actions = {
                    // 🆕 Refresh button
                    IconButton(onClick = { viewModel.refreshWebView() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh WebView")
                    }

                    // Existing settings button
                    IconButton(onClick = { viewModel.openDialog() }) {
                        Icon(Icons.Default.Settings, contentDescription = "Open URL Dialog")
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            WebViewComponent(url = viewModel.url)
        }

        if (viewModel.isDialogOpen) {
            UrlInputDialog(
                url = viewModel.inputUrl,
                onChange = viewModel::onInputUrlChange,
                onConfirm = viewModel::submitUrl,
                onDismiss = viewModel::closeDialog
            )
        }
    }
}

@Composable
fun UrlInputDialog(
    url: String,
    onChange: (String) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Enter URL") },
        text = {
            Column {
                OutlinedTextField(
                    value = url,
                    onValueChange = onChange,
                    label = { Text("URL") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("Submit")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}