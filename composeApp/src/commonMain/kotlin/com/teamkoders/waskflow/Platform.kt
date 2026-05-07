package com.teamkoders.waskflow

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform