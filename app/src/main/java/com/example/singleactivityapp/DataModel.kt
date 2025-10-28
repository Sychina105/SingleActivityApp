package com.example.singleactivityapp

import java.io.Serializable

data class DataModel(
    val id: Int,
    val title: String,
    val description: String,
    val details: String = ""
) : Serializable