package handlers

import com.sun.net.httpserver.HttpExchange
import com.sun.net.httpserver.HttpHandler
import kotlinx.serialization.json.Json
import enums.HttpStatusCode
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.encodeToJsonElement
import kotlinx.serialization.json.put
import objects.Users
import java.io.OutputStream

class UsersHandler : HttpHandler {
    override fun handle(exchange: HttpExchange) {
        val path = exchange.requestURI.path
        val method = exchange.requestMethod
        val headers = exchange.responseHeaders
        val resBody: OutputStream = exchange.responseBody

        when(path) {
            "/users" -> {
                when (method) {
                    "GET" -> {
                        try {
                            val users = Users.getAll()
                            val usersToJson = Json.parseToJsonElement(users.toString())
                            val response  = usersToJson.toString().toByteArray()

                            headers.set("Access-Control-Allow-Origin", "*")
                            headers.set("Content-Type", "application/json")

                            exchange.sendResponseHeaders(200, response.size.toLong())
                            resBody.use { outputStream ->
                                outputStream.write(response)
                            }
                        } catch(err: Exception) {
                            headers.set("Access-Control-Allow-Origin", "*")
                            headers.set("Content-Type", "application/json")
                            exchange.sendResponseHeaders(HttpStatusCode.INTERNAL_SERVER_ERROR.code, 0)

                            resBody.use { outputStream ->

                                val res = buildJsonObject {
                                    put("message", "There was an error when retrieving users")
                                }

                                outputStream.write(res.toString().toByteArray())
                            }
                        }
                    }

                    else -> exchange.sendResponseHeaders(HttpStatusCode.METHOD_NOT_ALLOWED.code, -1)
                }
            }

            else -> exchange.sendResponseHeaders(HttpStatusCode.NOT_FOUND.code, -1)
        }
    }
}