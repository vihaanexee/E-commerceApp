package com.codigenics.ecommerce_app.repositories;

import com.codigenics.ecommerce_app.entity.User;
import jakarta.validation.constraints.Email;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository <User, Long> {

    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);

    boolean existsByEmail( @Email String email);
}
