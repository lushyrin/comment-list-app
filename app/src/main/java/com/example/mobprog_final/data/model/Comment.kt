package com.example.mobprog_final.data.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

/**
 * Data class representing a Comment from JSONPlaceholder API
 */
data class Comment(
    @SerializedName("postId")
    val postId: Int,
    
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("email")
    val email: String,
    
    @SerializedName("body")
    val body: String
) : Serializable
