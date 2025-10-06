package com.example

import com.example.routes.taskRoutes
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    // Настройка JSON сериализации
    install(ContentNegotiation) {
        json()
    }

    // Настройка маршрутов
    routing {
        get("/") {
            call.respondText("Добро пожаловать в Task API!")
        }
        taskRoutes()
    }
}