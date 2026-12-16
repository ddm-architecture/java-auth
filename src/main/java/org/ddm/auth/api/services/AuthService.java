package org.ddm.auth.api.services;

import org.ddm.auth.api.repositories.AuthRepository;
import org.ddm.auth.api.schemas.UserResponse;

/**
 * Provides authentication operations.
 */
public class AuthService {

    private final AuthRepository repository;

    public AuthService(AuthRepository repository) {
        this.repository = repository;
    }

    /**
     * Signs in an existing user.
     */
    public UserResponse signIn(String email) {
        // Read user by email.
        var userID = repository.readUserIDByEmail(email);

        // Generate token simulation.
        var token = "demo-token-" + userID;

        // Return user response.
        return new UserResponse(token);
    }
}