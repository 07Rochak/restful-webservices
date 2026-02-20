package com.springboot.restful_webservices.mapper;

import com.springboot.restful_webservices.dto.UserDto;
import com.springboot.restful_webservices.entity.User;

public class UserMapper {
    public static UserDto mapToDto(User user){
        UserDto userDto = new UserDto(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail()
        );
        return userDto;
    }

    public static User mapToUser(UserDto userDto){
        User user = new User(
                userDto.getId(),
                userDto.getFirstName(),
                userDto.getLastName(),
                userDto.getEmail()
        );
        return user;
    }
}
