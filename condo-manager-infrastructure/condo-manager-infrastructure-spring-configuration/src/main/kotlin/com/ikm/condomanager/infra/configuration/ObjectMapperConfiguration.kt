package com.ikm.condomanager.infra.configuration

import com.fasterxml.jackson.annotation.JsonInclude
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import tools.jackson.databind.json.JsonMapper
import tools.jackson.module.kotlin.KotlinModule

/**
 * Spring configuration for [JsonMapper].
 */
@Configuration
class ObjectMapperConfiguration {

    /**
     * Bean producer for [JsonMapper] configured for:
     * 1. Do not serialize properties with null value,
     * 2. Use Jackson 3's built-in support for [java.time] objects
     * 3. Register kotlin module for deserializing data classes
     * 4. Configure writing dates/date-time as string in the form YYYY-MM-DDTHH:MM:SS
     */
    @Bean
    @Primary
    fun objectMapper(): JsonMapper =
        JsonMapper.builder()
            .addModule(KotlinModule.Builder().build())
            .changeDefaultPropertyInclusion { it.withValueInclusion(JsonInclude.Include.NON_NULL) }
            .build()
}
