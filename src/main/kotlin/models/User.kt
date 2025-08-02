package models

import kotlinx.serialization.Serializable

@Serializable
data class User(val name: String, val email: String, val languages: List<Language>?)
