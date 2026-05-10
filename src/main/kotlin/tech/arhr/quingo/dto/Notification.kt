package tech.arhr.quingo.dto

import java.util.*

data class Notification(
    val data: Map<String, String>,
    val type: NotificationType,
    val eventId: UUID,
    val timestamp: String,
)
