package a3_1_mod2_cs1.mounika.network

import a3_1_mod2_cs1.mounika.models.ChatRequest
import a3_1_mod2_cs1.mounika.models.ChatResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("chat")
    suspend fun sendMessage(
        @Body request: ChatRequest
    ): Response<ChatResponse>
}