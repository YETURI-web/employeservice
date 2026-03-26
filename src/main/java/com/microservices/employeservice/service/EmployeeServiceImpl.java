package com.microservices.employeservice.service;

import com.google.gson.Gson;
import com.microservices.employeservice.employeDTO.EmployeeDTO;
import com.microservices.employeservice.employeeRepository.EmployeeRepository;
import com.microservices.employeservice.feign.EmployeeInterface;
import com.microservices.employeservice.model.Employee;
import com.microservices.employeservice.model.Project;
import feign.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class EmployeeServiceImpl implements EmployeService{
    @Autowired
    EmployeeRepository employeeRepository;
    @Autowired
    EmployeeInterface employeeInterface;
    @Override
    public EmployeeDTO saveEmployee(Employee employee) {
        Employee employee1 = employeeRepository.save(employee);
        Project projectcode = employeeInterface.getByProjectcode(employee1.getAssignedProjects());
//        String s = response.body().toString();
//        System.out.println(s);
//        Gson gson = new Gson();
////        gson.fromJson(s,Po)
        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setId(employee1.getId());
        employeeDTO.setName(employee1.getName());
        employeeDTO.setPlace(employee1.getPlace());
        employeeDTO.setEmail(employee1.getEmail());
        employeeDTO.setProjectCode(projectcode.getProjectCode());
        employeeDTO.setProjectTeam(projectcode.getProjectTeam());

        return employeeDTO;
    }

    @Override
    public EmployeeDTO getEmployeeCode(Integer Id) {
       Employee employee = employeeRepository.findById(Id).get();
        System.out.println(employee);
        Project project = employeeInterface.getByProjectcode(employee.getAssignedProjects());
        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setId(employee.getId());
        employeeDTO.setName(employee.getName());
        employeeDTO.setPlace(employee.getPlace());
        employeeDTO.setEmail(employee.getEmail());
        employeeDTO.setProjectCode(project.getProjectCode());
        employeeDTO.setProjectTeam(project.getProjectTeam());
        return employeeDTO;
    }
}
