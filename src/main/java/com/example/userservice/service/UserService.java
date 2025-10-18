package com.example.userservice.service;

import com.example.userservice.dto.*;

import java.util.List;

public interface UserService {
    UserDTO createUser(CreateUserRequest request);
    UserDTO getUser(Long id);
    List<UserDTO> getAllUsers();
    UserDTO updateUser(Long id, CreateUserRequest request);
    void deleteUser(Long id);
}
