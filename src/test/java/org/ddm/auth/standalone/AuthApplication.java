package org.ddm.auth.standalone;

import org.ddm.auth.config.AuthConfiguration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Import;

/**
 * Runs the authentication module as a standalone application.
 */
@SpringBootConfiguration
@EnableAutoConfiguration
@Import({
    AuthConfiguration.class,
    StandaloneConfiguration.class
})
public class AuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuthApplication.class, args);
    }
}