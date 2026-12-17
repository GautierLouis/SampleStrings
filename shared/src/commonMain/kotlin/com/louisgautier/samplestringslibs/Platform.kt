package com.louisgautier.samplestringslibs

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform