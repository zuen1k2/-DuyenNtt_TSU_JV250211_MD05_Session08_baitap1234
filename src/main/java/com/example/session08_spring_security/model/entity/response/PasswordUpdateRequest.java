package com.example.session08_spring_security.model.entity.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class PasswordUpdateRequest {
    private String oldPassword;
    private String newPassword;
    private String confirmNewPassword;
}
