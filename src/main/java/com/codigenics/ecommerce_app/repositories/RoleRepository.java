package com.codigenics.ecommerce_app.repositories;

import com.codigenics.ecommerce_app.entity.AppRole;
import com.codigenics.ecommerce_app.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByRoleName(AppRole roleName);

}