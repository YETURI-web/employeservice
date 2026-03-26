package com.microservices.employeservice.service;

import com.microservices.employeservice.employeDTO.EmployeeDTO;
import com.microservices.employeservice.model.Employee;

public interface EmployeService {
    EmployeeDTO saveEmployee(Employee employee);
    EmployeeDTO getEmployeeCode(Integer Id);
}
