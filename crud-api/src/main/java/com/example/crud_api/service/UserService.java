package com.example.crud_api.service;

import java.util.List;

import com.example.crud_api.dto.UserDto;
import com.example.crud_api.model.User;

public interface UserService {
    User createUser(UserDto userDto);
    UserDto getUserById(String id);
    UserDto updateUser(String id, UserDto userDto);
    void deleteUser(String id);
    List<UserDto> getAllUsers();
    UserDto getUserByEmail(String email);
}
