package io.github.alexanderjabka.activityservice.model

import org.bson.types.ObjectId
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import org.springframework.data.mongodb.core.mapping.Field
import java.time.Instant

@Document(collection = "activity")
data class Activity(
    @Id
    val id: ObjectId? = null,

    @Field("user_id")
    val userId: Long,

    @Field("image_id")
    val imageId: Long,

    @Field("created_at")
    val createdAt: Instant,

    val status: ActivityStatus,
    val type: ActivityType
)
