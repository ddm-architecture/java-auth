package org.ddm.auth.config;

import org.ddm.auth.api.controllers.AuthController;
import org.ddm.auth.api.repositories.AuthRepository;
import org.ddm.auth.api.services.AuthService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Configures the authentication module and its dependencies.
 */
@Configuration(proxyBeanMethods = false)
public class AuthConfiguration {

    @Bean
    public AuthRepository authRepository(JdbcTemplate db) {
        return new AuthRepository(db);
    }

    @Bean
    public AuthService authService(AuthRepository repository) {
        return new AuthService(repository);
    }

    @Bean
    public AuthController authController(AuthService service) {
        return new AuthController(service);
    }
}