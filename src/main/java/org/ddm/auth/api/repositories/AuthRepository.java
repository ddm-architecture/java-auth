package org.ddm.auth.api.repositories;

import org.ddm.shared.errors.Errors;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Provides database access for the authentication module.
 */
public class AuthRepository {

    private final JdbcTemplate db;

    public AuthRepository(JdbcTemplate db) {
        this.db = db;
    }

    /**
     * Returns a user ID by email.
     */
    public long readUserIDByEmail(String email) {
        var query = """
            SELECT id
            FROM users
            WHERE email = ?
            """;

        try {
            return db.queryForObject(query, Long.class, email);
        } catch (EmptyResultDataAccessException e) {
            throw Errors.notFound();
        }
    }
}