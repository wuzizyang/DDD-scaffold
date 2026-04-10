package com.example.domain.user.service;

import com.example.domain.user.entity.User;
import com.example.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDomainService {

    private final UserRepository userRepository;

    public void validateUserNotExists(String username, String email) {
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists: " + username);
        }
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists: " + email);
        }
    }

    public User createUser(String username, String email, String phone) {
        validateUserNotExists(username, email);
        return new User(username, email, phone);
    }
}
