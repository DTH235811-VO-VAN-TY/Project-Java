package com.devcui.identity.service.repository;

import com.devcui.identity.service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    boolean existsByUsername(String username);
    boolean existsById(Long id);
    Optional<User> findByUsername(String username);
}
