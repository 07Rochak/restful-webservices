package com.springboot.restful_webservices.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(
        description = "UserDto model information"
)
public class UserDto {
    private Long id;

    // validation annotation with incorrect validation response message
    @NotEmpty(message = "User's first name should not be empty")
    @Schema(
            description = "user first name"
    )
    private String firstName;

    @NotEmpty(message = "User's last name should not be empty")
    @Schema(
            description = "user last name"
    )
    private String lastName;

    @Email(message = "Email should be valid")
    @NotEmpty(message = "User email should not be empty")
    @Schema(
            description = "user email id"
    )
    private String email;
}
