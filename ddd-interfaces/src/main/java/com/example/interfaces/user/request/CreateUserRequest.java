package com.example.interfaces.user.request;

import lombok.Data;

@Data
public class CreateUserRequest {
    private String username;
    private String email;
    private String phone;
}
