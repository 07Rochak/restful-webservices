package com.springboot.restful_webservices;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@OpenAPIDefinition(
		info = @Info(
				title = "Spring Boot Restful Webservices Application",
				description = "Spring Boot REST API application",
				version = "1.0",
				contact = @Contact(
						name = "Rochak",
						email = "rochakshrivastav02@gmail.com"
				)
		),
		externalDocs = @ExternalDocumentation(
				description = "SpringBoot User Documentation",
				url= "https://localhost:8080/"
		)
)
public class RestfulWebservicesApplication {

	@Bean
	public ModelMapper modelMapper(){
		return new ModelMapper();
	}

	public static void main(String[] args) {
		SpringApplication.run(RestfulWebservicesApplication.class, args);
	}

}
