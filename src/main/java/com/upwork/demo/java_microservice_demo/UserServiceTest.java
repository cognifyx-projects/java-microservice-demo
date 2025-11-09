// src/test/java/com/example/demo/UserServiceTest.java

package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    // Instance of the class being tested
    private final UserService userService = new UserService();

    @Test
    void testTokenGenerationForValidId() {
        // Test case 1: Standard ID check
        String token = userService.generateUserToken(550);
        assertTrue(token.startsWith("TOKEN-550"), "Token should start with the correct prefix and ID.");
    }

    @Test
    void testTokenGenerationIsCapitalizedForShortString() {
        // Test case 2: Testing edge case logic for shorter IDs
        String token = userService.generateUserToken(1);
        assertEquals("TOKEN-1", token, "Token for ID=1 should be capitalized as per service logic.");
    }

    @Test
    void testGetRoleByValidUserId() {
        // Test case 3: Check correct user role mapping
        String role = userService.getRoleByUserId(101);
        assertEquals("ADMIN", role);
    }

    @Test
    void testGetRoleByInvalidUserIdReturnsGuest() {
        // Test case 4: Check default handling (Guest)
        String role = userService.getRoleByUserId(999);
        assertEquals("GUEST", role);
    }
    
    @Test
    void testTokenGenerationThrowsExceptionForZeroId() {
        // Test case 5: Ensure exceptions are handled (critical for robust APIs)
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            userService.generateUserToken(0);
        });

        String expectedMessage = "User ID cannot be zero or negative.";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }
}
