package com.cjc.app.config;

import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Employee Management REST API",
                version = "1.0.0",
                description = "REST API for managing Employees with CRUD Operation, pagination, sorting, searching and filtering",
                contact = @Contact(
                        name = "Sahil Gurav",
                        email = "sahil@example.com",
                        url = "https://github.com/SahilllG0084"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.apache.org/licenses/LICENSE-2.0"
                )
        )
)
public class OpenApiConfig {
}
