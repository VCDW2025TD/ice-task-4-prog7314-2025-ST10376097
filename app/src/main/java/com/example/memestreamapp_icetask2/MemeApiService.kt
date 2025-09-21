package com.example.memestreamapp_icetask2.data

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface MemeApiService {

    @GET("memes")
    suspend fun getMemes(): List<Meme>

    @POST("memes")
    suspend fun uploadMeme(@Body meme: Meme): Response<Unit>
}
