package com.example.nallanudieducation.ui

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

class ChatViewModel : ViewModel() {
    val messages = mutableStateListOf<ChatMessage>()

    init {
        messages.add(ChatMessage("Hello J KANAKACHALA! I am your AI Teacher Assistant. How can I help you today?", false))
    }

    fun sendMessage(text: String) {
        if (text.isBlank()) return
        
        messages.add(ChatMessage(text, true))
        
        // Simulate AI Response
        viewModelScope.launch {
            delay(1000)
            val response = getSimulatedResponse(text)
            messages.add(ChatMessage(response, false))
        }
    }

    private fun getSimulatedResponse(query: String): String {
        val q = query.lowercase()
        return when {
            q.contains("photosynthesis") -> """
                Photosynthesis is how plants make food! 🌿
                
                Simply: 
                1. Plants take Sunlight (ಸೂರ್ಯನ ಬೆಳಕು)
                2. Water (ನೀರು)
                3. Air (ಗಾಳಿ)
                
                They mix these to make 'Sugar' for energy. It's like a plant's kitchen!
            """.trimIndent()
            q.contains("homework") -> "Sure! Just paste your homework question here. I can explain the math or science concepts behind it in simple Kannada. 📚"
            q.contains("pronounce") -> "To pronounce a word, just tap the speaker icon 🔊 next to it in the dictionary. You can also repeat after me!"
            q.contains("kannada") || q.contains("ಕನ್ನಡ") -> "ಹೌದು, ನಾನು ನಿಮಗೆ ಕನ್ನಡ ಮತ್ತು ಇಂಗ್ಲಿಷ್ ಎರಡರಲ್ಲೂ ಸಹಾಯ ಮಾಡಬಲ್ಲೆ. ನೀವು ಯಾವುದರ ಬಗ್ಗೆ ಕಲಿಯಲು ಬಯಸುತ್ತೀರಿ?"
            q.contains("kids") || q.contains("children") -> "I have a special Reading Assistant mode for kids! It reads words slowly so they can follow along. 👶📖"
            else -> "I'm your AI Teacher. You can ask me about Science, Math, or technical words. I'll explain them simply with examples! 😊"
        }
    }
}
