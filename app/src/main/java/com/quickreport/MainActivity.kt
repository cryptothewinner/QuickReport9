@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.quickreport

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dagger.hilt.android.AndroidEntryPoint
import androidx.hilt.navigation.compose.hiltViewModel
import com.quickreport.feature.ping.PingViewModel
import androidx.compose.material3.CenterAlignedTopAppBar   // ✅ gerekli import

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { QuickReportAppRoot() }
    }
}

@Composable
fun QuickReportAppRoot(vm: PingViewModel = hiltViewModel()) {
    val ui by vm.ui.collectAsState()

    MaterialTheme {
        Scaffold(topBar = { CenterAlignedTopAppBar(title = { Text("QuickReport9") }) }) { padding ->
            Column(
                Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = ui.prompt,
                    onValueChange = vm::updatePrompt,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Prompt") },
                    placeholder = { Text("Örn: Müşteri verisini analiz et...") },
                    singleLine = false,
                    minLines = 3
                )

                Button(
                    onClick = vm::send,
                    enabled = !ui.loading && ui.prompt.isNotBlank()
                ) {
                    Text(if (ui.loading) "Gönderiliyor..." else "Gönder")
                }

                ui.response?.let { Text("Yanıt:\n$it") }
                ui.error?.let { Text("Hata: $it", color = MaterialTheme.colorScheme.error) }
            }
        }
    }
}
