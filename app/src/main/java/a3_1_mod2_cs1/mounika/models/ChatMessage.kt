package a3_1_mod2_cs1.mounika.models

data class ChatMessage(
    val message: String,
    val isUser: Boolean,
    val timestamp: Long
)