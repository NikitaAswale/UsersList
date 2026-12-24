package com.example.userslist

class Repository {

    private val api = Retrofit.apiService

    suspend fun getUsers(): List<Response>{
        return try {
            api.getUsers()
        } catch (e: Exception) {
            emptyList()
        }
    }
}