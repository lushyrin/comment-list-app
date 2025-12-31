package com.example.mobprog_final.data.api

import com.example.mobprog_final.data.model.Comment
import retrofit2.Response
import retrofit2.http.GET

/**
 * Retrofit API Service for fetching comments
 */
interface CommentApiService {
    
    @GET("comments")
    suspend fun getComments(): Response<List<Comment>>
}
