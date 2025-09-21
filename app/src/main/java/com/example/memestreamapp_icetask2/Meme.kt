package com.example.memestreamapp_icetask2.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "memes")
data class Meme(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val caption: String,
    val imageUrl: String,
    val location: String?,
    val timestamp: Long,
    val userId: String,
    val isSynced: Boolean = false
)
