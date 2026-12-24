package com.example.userslist

import retrofit2.http.GET

interface APIService {
    @GET("users")
    suspend fun getUsers() : List<Response>
}