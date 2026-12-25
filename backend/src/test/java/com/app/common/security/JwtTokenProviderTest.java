package com.app.common.security;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class JwtTokenProviderTest {

    private static final UUID USER_ID = UUID.randomUUID();

    @Test
    void serversWithoutASecretDoNotShareAKey() {
        JwtTokenProvider first = new JwtTokenProvider("", 60_000, 60_000);
        JwtTokenProvider second = new JwtTokenProvider("", 60_000, 60_000);

        String token = first.generateToken(USER_ID, "asha@example.com", "USER");

        assertThat(first.validateToken(token)).isTrue();
        assertThat(second.validateToken(token)).isFalse();
    }

    @Test
    void theSameSecretWorksOnEveryServer() {
        String secret = "only-for-this-test-".repeat(4);
        String token = new JwtTokenProvider(secret, 60_000, 60_000).generateToken(USER_ID, "asha@example.com", "USER");

        assertThat(new JwtTokenProvider(secret, 60_000, 60_000).getUserIdFromToken(token)).isEqualTo(USER_ID);
    }
}
