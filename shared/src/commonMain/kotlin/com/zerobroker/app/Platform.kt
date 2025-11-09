package com.zerobroker.app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform