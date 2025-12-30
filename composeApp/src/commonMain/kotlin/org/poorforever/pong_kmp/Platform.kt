package org.poorforever.pong_kmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform