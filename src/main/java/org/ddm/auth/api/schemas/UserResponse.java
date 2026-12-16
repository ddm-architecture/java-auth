package org.ddm.auth.api.schemas;

/**
 * Represents a successful sign-in response.
 */
public record UserResponse(
    String token
) {}