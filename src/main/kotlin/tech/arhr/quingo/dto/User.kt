package tech.arhr.quingo.dto

import java.util.UUID

data class User(
    val id: UUID? = null,
    val email: String,
    val username: String,
)
