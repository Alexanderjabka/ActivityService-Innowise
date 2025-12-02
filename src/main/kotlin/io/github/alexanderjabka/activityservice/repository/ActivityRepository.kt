package io.github.alexanderjabka.activityservice.repository

import io.github.alexanderjabka.activityservice.model.Activity
import org.bson.types.ObjectId
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository

@Repository
interface ActivityRepository : MongoRepository<Activity, ObjectId>





