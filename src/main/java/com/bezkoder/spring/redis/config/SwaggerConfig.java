package com.bezkoder.spring.redis.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(
        info =
        @Info(
                title = "Redis Tutorial API",
                description = "Redis Tutorial API Documentation",
                version = "1.0")
)
@Configuration
public class SwaggerConfig {
}