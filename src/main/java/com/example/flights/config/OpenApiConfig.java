package com.example.flights.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Flights API",
                version = "v1",
                description = "API for querying flights",
                contact = @Contact(name = "Example", email = "dev@example.com"),
                license = @License(name = "MIT")
        )
)
public class OpenApiConfig {

}
