package com.apptolast.menufrontend

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform