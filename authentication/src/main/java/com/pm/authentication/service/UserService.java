package com.pm.authentication.service;

import com.pm.authentication.entity.User;
import com.pm.authentication.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public UserService(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    public String registerUser(User user) {
        String userName = user.getUserName();
        if (userRepository.existsByUserName(userName)) {
            return "Username alreadys exists try different username";
        }
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User registered successfully";
    }

    public User getByUserName(String userName) {
        return userRepository.findByUserName(userName);
    }
}
