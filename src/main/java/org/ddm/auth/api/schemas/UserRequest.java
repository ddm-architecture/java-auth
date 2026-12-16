package org.ddm.auth.api.schemas;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents a sign-in request.
 */
public record UserRequest(
    @NotBlank
    @Email
    String email
) {}