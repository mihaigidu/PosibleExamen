package com.example.posibleexamen

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform