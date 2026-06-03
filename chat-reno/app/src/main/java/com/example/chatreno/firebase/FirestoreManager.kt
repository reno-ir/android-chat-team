package com.example.chatreno.firebase
import com.google.firebase.firestore.FirebaseFirestore

class FirestoreManager {

    private val firestore = FirebaseFirestore.getInstance()

    fun saveMessage(
        text: String,
        sender: String
    ) {

        val message = hashMapOf(
            "text" to text,
            "sender" to sender
        )

        firestore
            .collection("messages")
            .add(message)
    }
}