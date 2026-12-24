package com.example.userslist

import android.location.Address

data class Response(
    val id : Int,
    val name : String,
    val username : String,
    val email : String,
    val address: Addres,
    val phone : String,
    val website : String,
    val company : Company
)

data class Addres(
    val street : String,
    val suite : String,
    val city : String,
    val zipcode : String,
    val geo : Geo
)

data class Geo(
    val lat : String,
    val Ing : String
)

data class Company(
    val name: String,
    val catchPhrase : String,
    val bs : String
)