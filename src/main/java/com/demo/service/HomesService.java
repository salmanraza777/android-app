package com.demo.service;

import com.demo.dto.CreateHomeRequestDTO;
import com.demo.entity.HomeEntity;
import com.demo.entity.UserEntity;
import com.demo.repository.HomeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HomesService {
    private final HomeRepository homeRepository;
    private final UsersService usersService;

    public HomesService(HomeRepository homeRepository, UsersService usersService) {
        this.homeRepository = homeRepository;
        this.usersService = usersService;
    }

    @Transactional
    public HomeEntity createHome(CreateHomeRequestDTO dto) {
        UserEntity user = usersService.findByUsername(dto.getUsername())
            .orElseThrow(() -> new IllegalArgumentException("User not found: " + dto.getUsername()));

        HomeEntity home = new HomeEntity();
        home.setName(dto.getName());
        home.setAddressLine1(dto.getAddressLine1());
        home.setAddressLine2(dto.getAddressLine2());
        home.setAddressLine3(dto.getAddressLine3());
        home.getUsers().add(user);
        
        return homeRepository.save(home);
    }
}