package utils

import com.sun.net.httpserver.HttpExchange
import enums.HttpStatusCode
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.encodeToJsonElement

inline fun <reified T> List<T>.toJSON(): JsonElement {
    return runCatching {
        Json.encodeToJsonElement(this)
    }.getOrElse { err ->
        when (err) {
            is SerializationException -> Json.encodeToJsonElement("There was not possible to encode the list to JSON.")
            else -> Json.encodeToJsonElement("Unexpected error: ${err.message}")
        }
    }
}

fun <T> sendResponse(exchange: HttpExchange, statusCode: HttpStatusCode, body: T) {
    val encodedBody = body.toString().toByteArray()
    exchange.sendResponseHeaders(statusCode.code, encodedBody.size.toLong())
    exchange.responseBody.use { outputStream ->
        outputStream.write(encodedBody)
    }
}