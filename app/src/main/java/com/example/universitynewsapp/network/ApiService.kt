package com.example.universitynewsapp.network

import com.example.universitynewsapp.models.Comment
import com.example.universitynewsapp.models.Post
import com.example.universitynewsapp.models.User
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("posts")
    suspend fun getAllPosts(): List<Post>

    @GET("posts/{id}/comments")
    suspend fun getCommentsForPost(@Path("id") postId: Int): List<Comment>

    @GET("users")
    suspend fun getAllUsers(): List<User>

    @GET("users/{id}")
    suspend fun getUserById(@Path("id") userId: Int): User

    @GET("users/{id}/posts")
    suspend fun getPostsForUser(@Path("id") userId: Int): List<Post>
}