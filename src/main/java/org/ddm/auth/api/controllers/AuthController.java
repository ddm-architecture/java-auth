package org.ddm.auth.api.controllers;

import jakarta.validation.Valid;

import org.ddm.auth.api.schemas.UserRequest;
import org.ddm.auth.api.schemas.UserResponse;
import org.ddm.auth.api.services.AuthService;
import org.ddm.shared.schemas.ApiResponse;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Handles authentication requests.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    /**
     * Signs in an existing user.
     */
    @PostMapping("/sign-in")
    public ApiResponse<UserResponse> signIn(
        @Valid @RequestBody UserRequest request
    ) {
        var response = service.signIn(request.email());
        return ApiResponse.success("Sign in successfully", response);
    }
}