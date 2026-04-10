package com.example.interfaces.user.controller;

import com.example.application.user.dto.CreateUserCommand;
import com.example.application.user.dto.UserDTO;
import com.example.application.user.service.UserApplicationService;
import com.example.interfaces.common.ApiResponse;
import com.example.interfaces.user.converter.UserConverter;
import com.example.interfaces.user.request.CreateUserRequest;
import com.example.interfaces.user.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserApplicationService userApplicationService;
    private final UserConverter userConverter;

    @PostMapping
    public ApiResponse<UserResponse> createUser(@RequestBody CreateUserRequest request) {
        CreateUserCommand command = userConverter.toCommand(request);
        UserDTO userDTO = userApplicationService.createUser(command);
        return ApiResponse.success(userConverter.toResponse(userDTO));
    }

    @GetMapping("/{id}")
    public ApiResponse<UserResponse> getUserById(@PathVariable Long id) {
        UserDTO userDTO = userApplicationService.getUserById(id);
        return ApiResponse.success(userConverter.toResponse(userDTO));
    }

    @GetMapping
    public ApiResponse<List<UserResponse>> getAllUsers() {
        List<UserDTO> users = userApplicationService.getAllUsers();
        List<UserResponse> responses = users.stream()
                .map(userConverter::toResponse)
                .collect(Collectors.toList());
        return ApiResponse.success(responses);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteUser(@PathVariable Long id) {
        userApplicationService.deleteUser(id);
        return ApiResponse.success();
    }
}
