package a3_1_mod2_cs1.mounika.models

data class ChatRequest(
    val message: String
)

data class ChatResponse(
    val response: String,
    val intent: String? = null,
    val confidence: Double? = null
)