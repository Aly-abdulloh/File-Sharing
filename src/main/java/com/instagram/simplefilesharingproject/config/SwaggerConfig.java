package com.instagram.simplefilesharingproject.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("File Sharing API")
                        .version("1.0")
                        .description("Fayllarni yuklash, ko'rish va o'chirish API")
                        .contact(new Contact()
                                .name("Ism Familiya")
                                .email("email@example.com")));
    }
}