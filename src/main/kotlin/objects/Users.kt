package objects

import kotlinx.serialization.Serializable
import models.Language
import models.User
import utils.randomize

@Serializable
object Users {
    private val users: List<User> = listOf(
        User("John Doe", "johndoe@example.com", listOf(
            Language("Kotlin", "kt"),
            Language("JavaScript", "js"),
            Language("GoLang", "go")
        ).randomize()),
        User("Jane Doe", "johndoe@example.com", listOf(
            Language("Kotlin", "kt"),
            Language("JavaScript", "js"),
            Language("GoLang", "go")
        ).randomize())
    )

    fun getAll(): List<User> {
        return this.users
    }
}