package com.example.shoppingapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI shoppingApiOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Shopping API")
                        .description("RESTful API for managing a shopping platform: products, categories, cart, and orders.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Shopping API Team")
                                .email("api@example.com"))
                        .license(new License()
                                .name("MIT")
                                .url("https://opensource.org/licenses/MIT")));
    }
}
