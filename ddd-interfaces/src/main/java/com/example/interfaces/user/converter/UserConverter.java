package com.example.interfaces.user.converter;

import com.example.application.user.dto.CreateUserCommand;
import com.example.application.user.dto.UserDTO;
import com.example.interfaces.user.request.CreateUserRequest;
import com.example.interfaces.user.response.UserResponse;
import org.springframework.stereotype.Component;

@Component
public class UserConverter {

    public CreateUserCommand toCommand(CreateUserRequest request) {
        return CreateUserCommand.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .phone(request.getPhone())
                .build();
    }

    public UserResponse toResponse(UserDTO dto) {
        return UserResponse.builder()
                .id(dto.getId())
                .username(dto.getUsername())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .status(dto.getStatus())
                .createdAt(dto.getCreatedAt() != null ? dto.getCreatedAt().toString() : null)
                .updatedAt(dto.getUpdatedAt() != null ? dto.getUpdatedAt().toString() : null)
                .build();
    }
}
    