package com.springboot.restful_webservices.services;

import com.springboot.restful_webservices.dto.UserDto;
import com.springboot.restful_webservices.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(User user);

    User getUserById(Long id);

    List<User> getAllUsers();

    User updateUser(User user);

    void deleteUser(Long id);

    User createUserWithUserDto(UserDto userDto);

    UserDto getUserByIdWithUserDto(Long id);

    List<UserDto> getAllUsersWithUserDto();

    UserDto updateUserWithUserDto(UserDto userDto);

}
