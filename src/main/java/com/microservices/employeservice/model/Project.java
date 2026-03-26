package com.microservices.employeservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@AllArgsConstructor
@NoArgsConstructor
public class Project {
    private Long projectCode;
    private String projectTeam;

}
