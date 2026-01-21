package com.example.leostore

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform