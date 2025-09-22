package com.example.memestreamapp_icetask2

import android.content.Context
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.auth.FirebaseAuth

object MessagingUtil {
    private val firestore = FirebaseFirestore.getInstance()

    fun registerTokenForUser(context: Context) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return
        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
            if (!task.isSuccessful) {
                return@addOnCompleteListener
            }
            val token = task.result

            firestore.collection("users").document(uid)
                .set(mapOf("fcmToken" to token), com.google.firebase.firestore.SetOptions.merge())
                .addOnSuccessListener { /* ok */ }
                .addOnFailureListener { /* log */ }
        }
    }

    fun subscribeToTrending(onComplete: (Boolean) -> Unit = {}) {
        FirebaseMessaging.getInstance().subscribeToTopic("trending")
            .addOnCompleteListener { onComplete(it.isSuccessful) }
    }

    fun unsubscribeFromTrending(onComplete: (Boolean) -> Unit = {}) {
        FirebaseMessaging.getInstance().unsubscribeFromTopic("trending")
            .addOnCompleteListener { onComplete(it.isSuccessful) }
    }

    fun subscribeToRegion(regionId: String, onComplete: (Boolean) -> Unit = {}) {
        FirebaseMessaging.getInstance().subscribeToTopic("region_$regionId")
            .addOnCompleteListener { onComplete(it.isSuccessful) }
    }
}
