package com.springboot.restful_webservices.controller;

import com.springboot.restful_webservices.dto.UserDto;
import com.springboot.restful_webservices.exception.ErrorDetails;
import com.springboot.restful_webservices.exception.ResourceNotFoundException;
import com.springboot.restful_webservices.mapper.UserMapper;
import com.springboot.restful_webservices.services.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import com.springboot.restful_webservices.entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;

import java.lang.module.ResolutionException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("api/users")
@Tag(
        name = "Spring Boot CRUD API Endpoints",
        description = "CRUD API Endpoints - create user, read user, update user, delete user"
)
public class UserController {
    private UserService userService;

    // building a create user REST API
    /*
    * JSON Object:
    * {
        "firstName": "Rochak",
        "lastName": "Shrivastav",
        "email": "rochakshrivastav02@gmail.com"
      }
      *
      * URL: http://localhost:8080/api/users
    * */
    @ApiResponse(
            responseCode = "201",
            description = "HTTP status 201 created"
    )
    @Operation(
            summary = "create user REST api",
            description = "REST API to create a user"
    )
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
        User savedUser = userService.createUser(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // Build a find by id GET REST API
    // url: http://localhost:8080/api/users/1
    @ApiResponse(
            responseCode = "200",
            description = "HTTP status 200 OK"
    )
    @Operation(
            summary = "get user REST api",
            description = "REST API to get a user"
    )
    @GetMapping("{id}")
    public ResponseEntity<User> getUserById(@PathVariable("id") Long id){
        User user = userService.getUserById(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    // Build a get all users GET REST API
    // url: http://localhost:8080/api/users
    @ApiResponse(
            responseCode = "200",
            description = "HTTP status 200 OK"
    )
    @Operation(
            summary = "get users REST api",
            description = "REST API to get all user"
    )
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){
        List<User> users= userService.getAllUsers();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    // Build a update user PUT REST API
    /*
    * JSON object:
    * {
        "firstName": "Restful",
        "lastName": "api",
        "email": "Restful.api@gmail.com"
      }
    * URL: http://localhost:8080/api/users/2
    * */
    @ApiResponse(
            responseCode = "200",
            description = "HTTP status 200 OK"
    )
    @Operation(
            summary = "update user REST api",
            description = "REST API to update a user"
    )
    @PutMapping("{id}")
    public ResponseEntity<User> updateUser(@PathVariable("id") Long id, @RequestBody User user){
        user.setId(id);
        User updated = userService.updateUser(user);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // Build a delete user DELETE REST API
    // URL: http://localhost:8080/api/users/2
    @ApiResponse(
            responseCode = "200",
            description = "HTTP status 200 OK"
    )
    @Operation(
            summary = "delete user REST api",
            description = "REST API to delete a user"
    )
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteUser(@PathVariable("id") Long id){
        userService.deleteUser(id);
        return new ResponseEntity<>("User successfully Deleted", HttpStatus.OK);
    }

    // Build a UserDto create user POST REST API
    // http://localhost:8080/api/users/userdto
    @ApiResponse(
            responseCode = "201",
            description = "HTTP status 201 created"
    )
    @Operation(
            summary = "create user REST api",
            description = "REST API to create a user"
    )
    @PostMapping("/userdto")
    public ResponseEntity<UserDto> createUserWithUserDto(@RequestBody @Valid UserDto userDto){
        User user = userService.createUserWithUserDto(userDto);
        UserDto savedUser = UserMapper.mapToDto(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // Build a find by id GET REST API
    // url: http://localhost:8080/api/users/1
    @ApiResponse(
            responseCode = "200",
            description = "HTTP status 200 OK"
    )
    @Operation(
            summary = "get user REST api",
            description = "REST API to get a user"
    )
    @GetMapping("/userdto/{id}")
    public ResponseEntity<UserDto> getUserByIdWithUserDto(@PathVariable("id") Long id){
        UserDto user = userService.getUserByIdWithUserDto(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @ApiResponse(
            responseCode = "200",
            description = "HTTP status 200 OK"
    )
    @Operation(
            summary = "get users REST api",
            description = "REST API to get all user"
    )
    @GetMapping("/userdto")
    public ResponseEntity<List<UserDto>> getAllUsersWithUserDto(){
        List<UserDto> users= userService.getAllUsersWithUserDto();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @ApiResponse(
            responseCode = "200",
            description = "HTTP status 200 OK"
    )
    @Operation(
            summary = "update user REST api",
            description = "REST API to update a user"
    )
    @PutMapping("/userdto/{id}")
    public ResponseEntity<UserDto> updateUserWithUserDto(@PathVariable("id") Long id, @RequestBody @Valid UserDto userDto){
        userDto.setId(id);
        UserDto updated = userService.updateUserWithUserDto(userDto);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleResourceNotFoundException(ResourceNotFoundException exception, WebRequest webRequest){
        ErrorDetails errorDetails = new ErrorDetails(
                LocalDateTime.now(),
                exception.getMessage(),
                webRequest.getDescription(false),
                "USER_NOT_FOUND"
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }
}
