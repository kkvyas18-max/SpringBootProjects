package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final S3Service s3Service;

    public UserService(UserRepository userRepository, S3Service s3Service) {
        this.userRepository = userRepository;
        this.s3Service = s3Service;
    }

    public User createUser(User user) throws IOException {

        s3Service.uploadFile(user.toString());
        return userRepository.save(user);


    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}