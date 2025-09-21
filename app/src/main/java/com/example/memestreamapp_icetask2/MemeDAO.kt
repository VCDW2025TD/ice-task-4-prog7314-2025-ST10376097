package com.example.memestreamapp_icetask2.data

import androidx.room.*

@Dao
interface MemeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeme(meme: Meme): Long

    @Update
    suspend fun updateMeme(meme: Meme)

    @Delete
    suspend fun deleteMeme(meme: Meme)

    @Query("SELECT * FROM memes ORDER BY timestamp DESC")
    suspend fun getAllMemes(): List<Meme>

    @Query("SELECT * FROM memes WHERE isSynced = 0")
    suspend fun getUnsyncedMemes(): List<Meme>
}
