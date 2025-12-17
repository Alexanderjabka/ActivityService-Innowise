package io.github.alexanderjabka.activityservice.dto

import com.fasterxml.jackson.annotation.JsonIgnoreProperties

@JsonIgnoreProperties(ignoreUnknown = true)
data class UserActivityPayload(
    val type: String,
    val imageId: Long,
    val userId: Long,
    val timestamp: String
)
