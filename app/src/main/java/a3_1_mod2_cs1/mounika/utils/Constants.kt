package a3_1_mod2_cs1.mounika.utils

import a3_1_mod2_cs1.mounika.models.ChatRequest

object Constants {
    // Change this to your computer's IP address when running on emulator
    // For emulator: 10.0.2.2
    // For physical device: Your computer's local IP address
    const val BASE_URL = "http://10.0.2.2:5000/"

    fun getChatRequest(message: String): ChatRequest {
        return ChatRequest(message)
    }
}