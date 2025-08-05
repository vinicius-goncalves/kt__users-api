package handlers

import com.sun.net.httpserver.HttpExchange
import com.sun.net.httpserver.HttpHandler
import enums.HttpStatusCode
import kotlinx.serialization.json.*
import models.User
import objects.Users
import utils.sendResponse
import utils.toJSON

class UsersHandler : HttpHandler {

    private fun handleGetAllUsers(exchange: HttpExchange) {
        runCatching {
            val users: List<User> = Users.getAll()
            sendResponse(exchange, HttpStatusCode.OK, users.toJSON())
        }.onFailure {
            sendResponse(exchange, HttpStatusCode.INTERNAL_SERVER_ERROR, buildJsonObject {
                put("message", "There was an error when loading users. Try again.")
                put("error_code", HttpStatusCode.INTERNAL_SERVER_ERROR.code)
            })
        }
    }

    private fun handleUsersEndpoint(exchange: HttpExchange) {
        when (exchange.requestMethod) {
            "GET" -> handleGetAllUsers(exchange)
            else -> exchange.sendResponseHeaders(HttpStatusCode.METHOD_NOT_ALLOWED.code, -1)
        }
    }

    private fun handleFindUserById(exchange: HttpExchange, path: String) {
        if(exchange.requestMethod != "GET") {
            return sendResponse(exchange, HttpStatusCode.METHOD_NOT_ALLOWED, buildJsonObject {
                put("message", "Method not allowed")
                put("error_code", HttpStatusCode.METHOD_NOT_ALLOWED.code)
            })
        }

        runCatching {
            val users: List<User> = Users.getAll()
            val id = path.split("/").lastOrNull()?.toInt() ?: 1
            val userFound = users.find { it.id == id }

            if(userFound == null) {
                sendResponse(exchange, HttpStatusCode.NOT_FOUND, buildJsonObject {
                    put("message", "User not found")
                    put("error_code", HttpStatusCode.NOT_FOUND.code)
                })
            } else {
                sendResponse(exchange, HttpStatusCode.OK, Json.encodeToJsonElement(userFound))
            }
        }
    }

    override fun handle(exchange: HttpExchange) {
        val path = exchange.requestURI.path

        exchange.responseHeaders.apply {
            set("Content-Type", "application/json")
            set("Access-Control-Allow-Origin", "*")
        }

        when {
            path == "/users" -> handleUsersEndpoint(exchange)
            path.startsWith("/users/") -> handleFindUserById(exchange, path)
            else -> exchange.sendResponseHeaders(HttpStatusCode.NOT_FOUND.code, -1)
        }
    }
}