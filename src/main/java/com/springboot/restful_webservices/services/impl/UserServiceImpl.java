package com.springboot.restful_webservices.services.impl;

import com.springboot.restful_webservices.dto.UserDto;
import com.springboot.restful_webservices.entity.User;
import com.springboot.restful_webservices.exception.ResourceNotFoundException;
import com.springboot.restful_webservices.mapper.UserMapper;
import com.springboot.restful_webservices.repository.UserRepository;
import com.springboot.restful_webservices.services.UserService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    // no use of @Autowired as in spring boot 4.3 if there is only one parameter in class then dependency injection
    // can be achieved using @AllArgsConstructor
    private UserRepository userRepository;

    private ModelMapper modelMapper;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User createUserWithUserDto(UserDto userDto){
//        User user = UserMapper.mapToUser(userDto);
        User user = modelMapper.map(userDto, User.class);
        return userRepository.save(user);
    }

    @Override
    public UserDto getUserByIdWithUserDto(Long id) {
        User user = userRepository.findById(id).get();
//        UserDto userDto = UserMapper.mapToDto(user);
        UserDto userDto = modelMapper.map(user, UserDto.class);
        return userDto;

    }

    @Override
    public List<UserDto> getAllUsersWithUserDto() {
        List<User> users = userRepository.findAll();
        List<UserDto> userDtoList = new ArrayList<>();
        for(User user: users){
//            UserDto dto = UserMapper.mapToDto(user);
            UserDto dto = modelMapper.map(user, UserDto.class);
            userDtoList.add(dto);
        }
        return userDtoList;
    }

    @Override
    public UserDto updateUserWithUserDto(UserDto userDto) {
//        User user = UserMapper.mapToUser(userDto);
        User user = modelMapper.map(userDto, User.class);
        user.setId(userDto.getId());
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setEmail(userDto.getEmail());
        User updated = userRepository.save(user);
        UserDto updateDto = UserMapper.mapToDto(updated);
        return updateDto;
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("User", "id", id)
        );
//        Optional<User> t = userRepository.findById(id);
//        return t.get();
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateUser(User user) {
        User existingUser = userRepository.findById(user.getId()).get();

        existingUser.setFirstName(user.getFirstName());
        existingUser.setLastName(user.getLastName());
        existingUser.setEmail(user.getEmail());

        return userRepository.save(existingUser);
    }

    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id).get();
        userRepository.delete(user);
    }
}
