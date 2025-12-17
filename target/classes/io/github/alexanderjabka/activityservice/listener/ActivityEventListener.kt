package io.github.alexanderjabka.activityservice.listener

import io.github.alexanderjabka.activityservice.dto.UserActivityPayload
import io.github.alexanderjabka.activityservice.model.ActivityStatus
import io.github.alexanderjabka.activityservice.model.ActivityType
import io.github.alexanderjabka.activityservice.service.ActivityPersistenceService
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
class ActivityEventListener(
    private val activityPersistenceService: ActivityPersistenceService
) {

    private val logger = LoggerFactory.getLogger(ActivityEventListener::class.java)

    @KafkaListener(topics = ["likes-events"])
    fun handleLikesTopic(payload: UserActivityPayload) {

        logger.info(
            "Received LIKE event: type={}, imageId={}, userId={}",
            payload.type, payload.imageId, payload.userId
        )

        when (payload.type) {
            "add_like" ->
                activityPersistenceService.persist(payload, ActivityStatus.CREATED, ActivityType.LIKE)

            "remove_like" ->
                activityPersistenceService.persist(payload, ActivityStatus.REMOVED, ActivityType.LIKE)
        }
    }

    @KafkaListener(topics = ["comments-events"])
    fun handleCommentsTopic(payload: UserActivityPayload) {

        logger.info(
            "Received COMMENT event: type={}, imageId={}, userId={}",
            payload.type, payload.imageId, payload.userId
        )

        when (payload.type) {
            "create_comment" ->
                activityPersistenceService.persist(payload, ActivityStatus.CREATED, ActivityType.COMMENT)

            "remove_comment" ->
                activityPersistenceService.persist(payload, ActivityStatus.REMOVED, ActivityType.COMMENT)
        }
    }
}
