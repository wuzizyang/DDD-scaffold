package com.example.infrastructure.user.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.domain.user.entity.User;
import com.example.domain.user.entity.UserStatus;
import com.example.domain.user.repository.UserRepository;
import com.example.infrastructure.user.persistence.mybatis.dataobject.UserDO;
import com.example.infrastructure.user.persistence.mybatis.mapper.UserMapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final UserMapper userMapper;

    @Override
    public User save(User user) {
        UserDO userDO = toDO(user);
        userMapper.save(userDO);
        return toEntity(userDO);
    }

    @Override
    public Optional<User> findById(Long id) {
        return null;
    }

    @Override
    public List<User> findAll() {
        return null;
    }

    @Override
    public void deleteById(Long id) {
        return;
    }

    @Override
    public boolean existsByUsername(String username) {
        return false;
    }

    @Override
    public boolean existsByEmail(String email) {
        return false;
    }

    private UserDO toDO(User user) {
        return null;
    }


    private User toEntity(UserDO userDO) {
        if (userDO == null) {
            return null;
        }
        User user = new User();
        user.setId(userDO.getId());
        user.setUsername(userDO.getUsername());
        user.setEmail(userDO.getEmail());
        user.setPhone(userDO.getPhone());
        user.setStatus(UserStatus.valueOf(userDO.getStatus()));
        user.setCreatedAt(userDO.getCreatedAt());
        user.setUpdatedAt(userDO.getUpdatedAt());
        return user;
    }

}
