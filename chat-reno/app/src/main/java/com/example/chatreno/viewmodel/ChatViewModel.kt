package com.example.chatreno.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.chatreno.data.model.Message
import com.example.chatreno.firebase.FirestoreManager

class ChatViewModel : ViewModel() {

    private val firestoreManager = FirestoreManager()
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

            firestoreManager.saveMessage(
                text = messageText,
                sender = username
            )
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