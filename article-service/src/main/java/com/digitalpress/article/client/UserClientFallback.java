package com.digitalpress.article.client;

import org.springframework.stereotype.Component;

@Component
public class UserClientFallback implements UserClient {

    @Override
    public UserResponse getUserById(Long id) {
        UserResponse fallback = new UserResponse();
        fallback.setId(id);
        fallback.setUsername("Unknown");
        fallback.setEmail("unknown@digitalpress.com");
        fallback.setRole("UNKNOWN");
        return fallback;
    }
}
