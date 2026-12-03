package com.ticketforge.dto;

import com.ticketforge.model.User;

public class UserResponse {
    private final long id;
    private final String name;
    private final String email;
    private final String role;

    public UserResponse(long id, String name, String email, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole().name());
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
}
