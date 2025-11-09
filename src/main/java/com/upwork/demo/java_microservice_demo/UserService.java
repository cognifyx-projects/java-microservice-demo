// src/main/java/com/example/demo/UserService.java

package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    // Simulates a quick utility method for a microservice
    public String generateUserToken(int userId) {
        if (userId <= 0) {
            // Real-world exception handling
            throw new IllegalArgumentException("User ID cannot be zero or negative.");
        }
        
        // In a secure scenario, this would involve hashing, signing, and encryption.
        String baseToken = "TOKEN-" + String.valueOf(userId);
        
        // Add a simple check to demonstrate security awareness (e.g., length check)
        if (baseToken.length() < 10) {
            return baseToken.toUpperCase();
        }
        return baseToken;
    }

    // Simulates a data retrieval call
    public String getRoleByUserId(int userId) {
        if (userId == 101) return "ADMIN";
        if (userId == 202) return "USER";
        return "GUEST";
    }
}
