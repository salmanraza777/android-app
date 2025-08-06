package com.demo.service;

import com.demo.dto.CreateUserRequestDTO;
import com.demo.entity.UserEntity;
import com.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UsersService {
    private final UserRepository userRepository;

    public UsersService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserEntity createUser(CreateUserRequestDTO dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new IllegalArgumentException("User with username " + dto.getUsername() + " already exists");
        }

        UserEntity user = new UserEntity();
        user.setUsername(dto.getUsername());
        return userRepository.save(user);
    }

    public Optional<UserEntity> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}