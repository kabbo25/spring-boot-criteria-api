package com.codemania.criteriaapi.dto;

import com.codemania.criteriaapi.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for User API responses
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private Boolean active;
    private String departmentName;
    private String departmentLocation;

    public static UserResponse from(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setActive(user.getActive());

        if (user.getDepartment() != null) {
            response.setDepartmentName(user.getDepartment().getName());
            response.setDepartmentLocation(user.getDepartment().getLocation());
        }

        return response;
    }
}
