package objects

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.encodeToJsonElement
import models.Language
import models.User

@Serializable
object Users {
    private val users: List<User> = listOf(
        User(1, "John Doe", "johndoe@example.com", listOf(
            Language("Kotlin", "kt"),
            Language("JavaScript", "js"),
            Language("GoLang", "go")
        )),
        User(2, "Jane Doe", "johndoe@example.com", listOf(
            Language("Kotlin", "kt"),
            Language("JavaScript", "js"),
            Language("GoLang", "go")
        ))
    )

    fun getAll(): List<User> {
        return this.users.map { user ->
            user.copy(languages = user.languages?.shuffled())
        }
    }
}