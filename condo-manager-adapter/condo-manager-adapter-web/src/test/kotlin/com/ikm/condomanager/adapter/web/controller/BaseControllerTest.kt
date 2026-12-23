package com.ikm.condomanager.adapter.web.controller

import com.ikm.condomanager.infra.configuration.ObjectMapperConfiguration
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.context.annotation.Import
import org.springframework.test.web.servlet.MockMvc
import tools.jackson.databind.json.JsonMapper

/**
 * Base WebMvc test.
 */
@WebMvcTest
@Import(ObjectMapperConfiguration::class)
open class BaseControllerTest {
    @Autowired
    private lateinit var objectMapper: JsonMapper

    @Autowired
    protected lateinit var mvc: MockMvc

    /**
     * Helper function to convert [Any] object to json string.
     */
    fun Any.toJsonString(): String =
        objectMapper.writeValueAsString(this)
}
