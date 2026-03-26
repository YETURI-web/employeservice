package com.microservices.employeservice.employeDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {
    private Integer id;
    private String name;
    private String email;
    private Long projectCode;
    private String projectTeam;
    private String place;
}