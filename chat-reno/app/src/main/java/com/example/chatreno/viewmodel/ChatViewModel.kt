package com.example.chatreno.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.chatreno.data.model.Message

class ChatViewModel : ViewModel() {

    var messageText by mutableStateOf("")
        private set

    val messages = mutableStateListOf(

        Message(
            text = "Hola",
            sender = "Sistema"
        ),

        Message(
            text = "Bienvenido al chat",
            sender = "Sistema"
        )
    )

    fun updateMessageText(newText: String) {

        messageText = newText
    }

    fun sendMessage(username: String) {

        if (messageText.isNotBlank()) {

            messages.add(

                Message(
                    text = messageText,
                    sender = username
                )
            )

            messageText = ""
        }
    }
}