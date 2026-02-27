package com.codigenics.ecommerce_app.repositories;

import com.codigenics.ecommerce_app.entity.User;
import jakarta.validation.constraints.Email;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface UserRepository extends JpaRepository <User, Long> {
    boolean existsByUserName(String username);

    boolean existsByEmail( @Email String email);
}
