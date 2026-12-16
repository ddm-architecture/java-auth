package org.ddm.auth.standalone;

import org.ddm.shared.filters.RequestLoggingFilter;
import org.ddm.shared.handlers.GlobalExceptionHandler;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * Configures shared infrastructure for standalone execution.
 */
@Configuration(proxyBeanMethods = false)
@Import(GlobalExceptionHandler.class)
public class StandaloneConfiguration {

    @Bean
    public RequestLoggingFilter requestLoggingFilter() {
        return new RequestLoggingFilter();
    }
}