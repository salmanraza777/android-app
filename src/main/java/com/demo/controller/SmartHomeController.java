package com.demo.controller;

import com.demo.dto.CreateHomeRequestDTO;
import com.demo.dto.CreateUserRequestDTO;
import com.demo.entity.HomeEntity;
import com.demo.entity.UserEntity;
import com.demo.service.HomesService;
import com.demo.service.UsersService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SmartHomeController {
    private final UsersService usersService;
    private final HomesService homesService;

    public SmartHomeController(UsersService usersService, HomesService homesService) {
        this.usersService = usersService;
        this.homesService = homesService;
    }

    @PostMapping("/users")
    public ResponseEntity<UserEntity> createUser(@Valid @RequestBody CreateUserRequestDTO dto) {
        UserEntity user = usersService.createUser(dto);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/homes")
    public ResponseEntity<HomeEntity> createHome(@Valid @RequestBody CreateHomeRequestDTO dto) {
        HomeEntity home = homesService.createHome(dto);
        return ResponseEntity.ok(home);
    }
}