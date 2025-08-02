package models

import kotlinx.serialization.Serializable

@Serializable
data class Language(val name: String, val extension: String)
