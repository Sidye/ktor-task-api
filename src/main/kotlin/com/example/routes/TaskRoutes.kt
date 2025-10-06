package com.example.routes

import com.example.models.CreateTaskRequest
import com.example.models.ErrorResponse
import com.example.models.Task
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

// Временное хранилище задач
private val tasks = mutableListOf(
    Task(1, "Изучить Ktor", "Пройти основы Ktor", false),
    Task(2, "Создать API", "Реализовать REST API", false)
)
private var nextId = 3

fun Route.taskRoutes() {
    route("/tasks") {
        // GET /tasks - получить все задачи
        get {
            val status = call.request.queryParameters["status"]
            val filteredTasks = when (status) {
                "completed" -> tasks.filter { it.completed }
                "active" -> tasks.filter { !it.completed }
                else -> tasks
            }
            call.respond(HttpStatusCode.OK, filteredTasks)
        }

        // GET /tasks/{id} - получить задачу по ID
        get("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            if (id == null) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    ErrorResponse("ID должен быть числом")
                )
                return@get
            }

            val task = tasks.find { it.id == id }
            if (task == null) {
                call.respond(
                    HttpStatusCode.NotFound,
                    ErrorResponse("Задача с ID $id не найдена")
                )
            } else {
                call.respond(HttpStatusCode.OK, task)
            }
        }

        // POST /tasks - создать новую задачу
        post {
            try {
                val request = call.receive<CreateTaskRequest>()

                if (request.title.isBlank()) {
                    call.respond(
                        HttpStatusCode.BadRequest,
                        ErrorResponse("Название задачи не может быть пустым")
                    )
                    return@post
                }

                val newTask = Task(
                    id = nextId++,
                    title = request.title,
                    description = request.description
                )
                tasks.add(newTask)
                call.respond(HttpStatusCode.Created, newTask)
            } catch (e: Exception) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    ErrorResponse("Неверный формат данных")
                )
            }
        }

        // DELETE /tasks/{id} - удалить задачу
        delete("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            if (id == null) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    ErrorResponse("ID должен быть числом")
                )
                return@delete
            }

            val removed = tasks.removeIf { it.id == id }
            if (removed) {
                call.respond(
                    HttpStatusCode.OK,
                    mapOf("message" to "Задача успешно удалена")
                )
            } else {
                call.respond(
                    HttpStatusCode.NotFound,
                    ErrorResponse("Задача с ID $id не найдена")
                )
            }
        }
    }
}