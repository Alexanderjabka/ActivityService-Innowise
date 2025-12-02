package io.github.alexanderjabka.activityservice.service

import io.github.alexanderjabka.activityservice.dto.UserActivityPayload
import io.github.alexanderjabka.activityservice.model.Activity
import io.github.alexanderjabka.activityservice.model.ActivityStatus
import io.github.alexanderjabka.activityservice.model.ActivityType
import io.github.alexanderjabka.activityservice.repository.ActivityRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import java.time.Instant

@Service
class ActivityPersistenceService(
    private val activityRepository: ActivityRepository
) {

    private val logger = LoggerFactory.getLogger(ActivityPersistenceService::class.java)

    fun persist(payload: UserActivityPayload, status: ActivityStatus, type: ActivityType) {
        val activity = Activity(
            userId = payload.userId,
            imageId = payload.imageId,
            createdAt = Instant.parse(payload.timestamp),
            status = status,
            type = type
        )

        activityRepository.save(activity)
        logger.debug(
            "Stored {} activity for user {} and image {}",
            type, payload.userId, payload.imageId
        )
    }
}
