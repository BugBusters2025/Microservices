package com.pm.authentication.service;

import java.util.Objects;

import com.pm.authentication.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class UserInfoDetailsService implements UserDetailsService {
    private static final Logger log = LoggerFactory.getLogger(UserInfoDetailsService.class);
    private final UserService userService;

    public UserInfoDetailsService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
        User user = userService.getByUserName(userName);
        if (Objects.isNull(user)) {
            log.error("User not found with username {}", userName);
            throw new UsernameNotFoundException("User not found");
        }
        return new CustomUserDetails(user);
    }
}
