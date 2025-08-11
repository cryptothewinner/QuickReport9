package com.quickreport.data.remote.api

import okhttp3.ResponseBody
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Url

data class PromptRequest(
    val prompt: String,
    val metadata: Map<String, String>? = null
)

interface QuickReportApi {
    @POST
    suspend fun runPrompt(
        @Url fullUrl: String,
        @Body body: PromptRequest
    ): ResponseBody
}
