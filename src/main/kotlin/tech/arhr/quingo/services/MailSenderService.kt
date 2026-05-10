package tech.arhr.quingo.services

import io.quarkus.mailer.Mail
import io.quarkus.mailer.reactive.ReactiveMailer
import io.quarkus.qute.Template
import io.smallrye.mutiny.coroutines.awaitSuspending
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import org.jboss.logging.Logger
import tech.arhr.quingo.dto.User
import tech.arhr.quingo.kafka.consumers.SimpleConsumer

@ApplicationScoped
class MailSenderService {
    private val log: Logger = Logger.getLogger(SimpleConsumer::class.java)

    @Inject
    lateinit var reactiveMailer: ReactiveMailer

    @Inject
    lateinit var verify_email: Template

    @Inject
    lateinit var reset_password: Template

    suspend fun sendVerifyEmail(user: User, token: String) {
        val email = user.email
        val username = user.username

        val verificationLink = "https://quingo.arhr.tech/verify-email?token=$token"

        try {
            val htmlBody = verify_email
                .data("link", verificationLink)
                .data("username", username)
                .render()

            reactiveMailer.send(
                Mail.withHtml(
                    email,
                    "Quingo account confirmation",
                    htmlBody
                )
            ).awaitSuspending()
            log.info("✅ Sent to $email")
        } catch (e: Exception) {
            log.error("❌ Error processing email for $email", e)
            throw e
        }
    }

    suspend fun sendResetPassword(user: User, token: String) {
        val email = user.email
        val username = user.username

        val verificationLink = "https://quingo.arhr.tech/reset-password?token=$token"

        try {
            val htmlBody = reset_password
                .data("link", verificationLink)
                .data("username", username)
                .render()

            reactiveMailer.send(
                Mail.withHtml(
                    email,
                    "Reset account password",
                    htmlBody
                )
            ).awaitSuspending()
            log.info("✅ Sent to $email")
        } catch (e: Exception) {
            log.error("❌ Error processing email for $email", e)
            throw e
        }
    }
}