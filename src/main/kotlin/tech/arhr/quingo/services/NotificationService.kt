package tech.arhr.quingo.services

import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import tech.arhr.quingo.dto.Notification
import tech.arhr.quingo.dto.NotificationType
import tech.arhr.quingo.dto.User
import java.util.*

@ApplicationScoped
class NotificationService {
    @Inject
    lateinit var mailSender: MailSenderService

    suspend fun process(notif: Notification) {
        val user = extractUser(notif)
        val token = extractToken(notif)

        when (notif.type) {
            NotificationType.VERIFY_EMAIL -> mailSender.sendVerifyEmail(user, token)
            NotificationType.RESET_PASSWORD -> mailSender.sendResetPassword(user, token)
        }

    }

    private fun extractUser(notif: Notification): User {
        val email = notif.data["email"] ?: throw IllegalArgumentException("Email is missing")
        val id = null //UUID.fromString(notif.data["userid"])
        val username = notif.data["username"] ?: "unknown user"

        return User(
            email = email,
            username = username,
            id = id
        )
    }

    private fun extractToken(notif: Notification): String {
        val token = notif.data["verificationToken"] ?: throw IllegalArgumentException("Token is missing")
        return token
    }
}