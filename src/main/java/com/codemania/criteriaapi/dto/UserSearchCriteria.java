package com.codemania.criteriaapi.dto;

import lombok.Data;

/**
 * DTO for user search parameters
 * Used to build dynamic queries with Criteria API
 */
@Data
public class UserSearchCriteria {
    private String username;
    private String email;
    private Boolean active;
    private Long departmentId;
    private String departmentName;
    private String departmentLocation;
}
