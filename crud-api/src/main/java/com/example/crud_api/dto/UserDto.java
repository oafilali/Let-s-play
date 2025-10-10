package com.example.crud_api.dto;

import lombok.Data;

@Data
public class UserDto {
    private String id;
    private String name;
    private String email;
    private String password;
    private String role;
}
