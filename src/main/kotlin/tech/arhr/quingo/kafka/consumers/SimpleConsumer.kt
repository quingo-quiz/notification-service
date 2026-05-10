package tech.arhr.quingo.kafka.consumers

import io.quarkus.mailer.reactive.ReactiveMailer
import io.quarkus.qute.Template
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import org.eclipse.microprofile.reactive.messaging.Incoming
import tech.arhr.quingo.dto.Notification
import tech.arhr.quingo.services.NotificationService

@ApplicationScoped
class SimpleConsumer {
    @Inject
    lateinit var notificationService: NotificationService

    @Inject
    lateinit var reactiveMailer: ReactiveMailer

    @Inject
    lateinit var verify_email: Template

    @Incoming("notifications-in")
    suspend fun consume(notif: Notification) {
        notificationService.process(notif)
    }
}