package com.blogapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI blogApiOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("Blog Management Rest API")
                        .description("Spring Boot RESTful API for managing blog posts, categories, and comments.")
                        .version("1.0")
                        .contact(new Contact().name("Visah Jha").email("vishal@example.com")));
    }
}
