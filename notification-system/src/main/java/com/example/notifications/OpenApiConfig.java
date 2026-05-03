package com.example.notifications;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

//OpenAPI configuration provides the metadata for swagger UI
@Configuration
@OpenAPIDefinition(info = @Info(
        title = "Notification API",
        version = "1.0",
        description = "Rest API for sending notifications via email or SMS"))
public class OpenApiConfig {
}
