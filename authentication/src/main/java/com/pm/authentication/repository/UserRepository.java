package com.pm.authentication.repository;

import java.util.UUID;

import com.pm.authentication.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    boolean existsByUserName(String userName);
    User findByUserName(String userName);
}
