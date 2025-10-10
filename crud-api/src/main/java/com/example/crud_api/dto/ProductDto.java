package com.example.crud_api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductDto {
    private String id;
    @NotBlank
    private String name;
    private String description;
    @NotNull
    @DecimalMin("0.01")
    private Double price;
    @NotBlank
    private String userId;
}
