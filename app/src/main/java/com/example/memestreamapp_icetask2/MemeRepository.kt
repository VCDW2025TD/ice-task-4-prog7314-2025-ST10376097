package com.example.memestreamapp_icetask2.data

import android.content.Context

class MemeRepository(context: Context, private val apiService: MemeApiService) {

    private val memeDao = AppDatabase.getDatabase(context).memeDao()

    //insert a new meme
    suspend fun addMeme(meme: Meme) {
        memeDao.insertMeme(meme)

        syncMemes()
    }

    //get memes for RecyclerView
    suspend fun getMemes(): List<Meme> {
        return memeDao.getAllMemes()
    }

    //sync local unsynced memes to server
    suspend fun syncMemes() {
        val unsynced = memeDao.getUnsyncedMemes()
        unsynced.forEach { meme ->
            try {
                val response = apiService.uploadMeme(meme)
                if (response.isSuccessful) {
                    memeDao.updateMeme(meme.copy(isSynced = true))
                }
            } catch (e: Exception) {
            }
        }
        //fetch latest from server and update RoomDB
        val latestMemes = apiService.getMemes()
        latestMemes.forEach { meme ->
            memeDao.insertMeme(meme)
        }
    }
}
