package io.github.alexanderjabka.activityservice.config

import io.github.alexanderjabka.activityservice.dto.UserActivityPayload
import org.apache.kafka.clients.consumer.ConsumerConfig
import org.apache.kafka.common.serialization.StringDeserializer
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.annotation.EnableKafka
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory
import org.springframework.kafka.core.ConsumerFactory
import org.springframework.kafka.core.DefaultKafkaConsumerFactory
import org.springframework.kafka.support.serializer.JsonDeserializer

@EnableKafka
@Configuration
class KafkaConsumerConfig(
    @Value("\${spring.kafka.bootstrap-servers:localhost:9092}")
    private val bootstrapServers: String,
    @Value("\${spring.kafka.consumer.group-id:activity-service-consumer}")
    private val groupId: String
) {

    @Bean
    fun activityConsumerFactory(): ConsumerFactory<String, UserActivityPayload> {
        val props = mapOf(
            ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG to bootstrapServers,
            ConsumerConfig.GROUP_ID_CONFIG to groupId,
            ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG to StringDeserializer::class.java,
            ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG to JsonDeserializer::class.java
        )

        val jsonDeserializer = JsonDeserializer(UserActivityPayload::class.java).apply {
            addTrustedPackages("*")
            setUseTypeMapperForKey(false)
        }

        return DefaultKafkaConsumerFactory(
            props,
            StringDeserializer(),
            jsonDeserializer
        )
    }

    @Bean(name = ["kafkaListenerContainerFactory"])
    fun activityKafkaListenerContainerFactory(
        activityConsumerFactory: ConsumerFactory<String, UserActivityPayload>
    ): ConcurrentKafkaListenerContainerFactory<String, UserActivityPayload> {
        return ConcurrentKafkaListenerContainerFactory<String, UserActivityPayload>().apply {
            setConsumerFactory(activityConsumerFactory)
        }
    }
}

