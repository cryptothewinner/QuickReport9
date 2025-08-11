package com.quickreport.data.repository

import com.quickreport.BuildConfig
import com.quickreport.data.remote.api.PromptRequest
import com.quickreport.data.remote.api.QuickReportApi
import okhttp3.ResponseBody
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class QuickReportRepository @Inject constructor(
    private val api: QuickReportApi
) {
    private fun fullWebhookUrl(): String = BuildConfig.N8N_FULL_WEBHOOK

    suspend fun sendPrompt(prompt: String): Result<String> {
        return try {
            val body: ResponseBody = api.runPrompt(
                fullUrl = fullWebhookUrl(),
                body = PromptRequest(prompt = prompt)
            )
            Result.success(body.string())        // JSON/metin ne gelirse düz string
        } catch (e: Exception) {
            // Burada tüm ağ/SSL/HTTP hataları toplanır; app kapanmaz
            val msg = when (e) {
                is HttpException -> "HTTP ${e.code()}: ${e.message()}"
                is IOException   -> "Ağ hatası: ${e.localizedMessage ?: "IO"}"
                else             -> "Hata: ${e.localizedMessage ?: e::class.java.simpleName}"
            }
            Result.failure(RuntimeException(msg, e))
        }
    }
}
