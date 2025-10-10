package com.example.crud_api.security;

import com.example.crud_api.model.User;
import com.example.crud_api.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component("customSecurityExpression")
public class CustomSecurityExpression {

    private final UserRepository userRepository;

    public CustomSecurityExpression(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean isUser(Authentication authentication, String id) {
        String email = ((UserDetails) authentication.getPrincipal()).getUsername();
        User user = userRepository.findByEmail(email).orElse(null);
        return user != null && user.getId().equals(id);
    }
}
