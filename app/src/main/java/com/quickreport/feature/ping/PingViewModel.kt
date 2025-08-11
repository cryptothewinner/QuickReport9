package com.quickreport.feature.ping

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.quickreport.data.repository.QuickReportRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PromptUiState(
    val loading: Boolean = false,
    val prompt: String = "",
    val response: String? = null,
    val error: String? = null
)

@HiltViewModel
class PingViewModel @Inject constructor(
    private val repo: QuickReportRepository
) : ViewModel() {

    private val _ui = MutableStateFlow(PromptUiState())
    val ui: StateFlow<PromptUiState> = _ui

    fun updatePrompt(text: String) = _ui.update { it.copy(prompt = text) }

    fun send() {
        val p = _ui.value.prompt.trim()
        if (p.isEmpty()) return
        viewModelScope.launch {
            _ui.update { it.copy(loading = true, error = null, response = null) }
            val r = repo.sendPrompt(p)
            _ui.update {
                r.fold(
                    onSuccess = { s -> it.copy(loading = false, response = s) },
                    onFailure = { e -> it.copy(loading = false, error = e.message ?: "Bilinmeyen hata") }
                )
            }
        }
    }
}
