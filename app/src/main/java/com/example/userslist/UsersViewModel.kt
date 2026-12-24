package com.example.userslist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UsersViewModel : ViewModel() {
    private val repository = Repository()

    private val _users = MutableStateFlow<List<Response>>(emptyList())
    val users: StateFlow<List<Response>> = _users

    init {
        fetchUsersdata()
    }

    fun fetchUsersdata() {
        viewModelScope.launch {
            _users.value = repository.getUsers()
        }
    }
}