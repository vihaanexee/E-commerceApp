package com.codigenics.ecommerce_app.security.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class LoginResponse {
    private Long id;
    private String jwtToken;
    private String username;
    private List<String> roles;

    public LoginResponse(Long id ,String userName, List<String> roles, String jwtToken) {
        this.username = userName;
        this.roles = roles;
        this.jwtToken = jwtToken;
    }
}
