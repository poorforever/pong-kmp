package org.poorforever.pong_kmp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "pong_kmp",
    ) {
        App()
    }
}