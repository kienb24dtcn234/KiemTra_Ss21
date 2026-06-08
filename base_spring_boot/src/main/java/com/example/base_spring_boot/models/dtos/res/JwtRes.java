package com.example.base_spring_boot.models.dtos.res;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class JwtRes {
    private String fullName;
    private String accessToken;
    @Builder.Default
    private final String type = "Bearer";
    private String refreshToken;
    private Set<String> roles;
}
