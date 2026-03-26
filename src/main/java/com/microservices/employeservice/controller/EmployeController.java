package com.microservices.employeservice.controller;

import com.microservices.employeservice.employeDTO.EmployeeDTO;
import com.microservices.employeservice.model.Employee;
import com.microservices.employeservice.model.Project;
import com.microservices.employeservice.service.EmployeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employe")
public class EmployeController {
    @Autowired
    EmployeService employeService;

    @PostMapping("/save")
    public ResponseEntity<EmployeeDTO> saveProjectDetails(@RequestBody Employee employee){
        return new ResponseEntity<>(employeService.saveEmployee(employee), HttpStatus.OK);
    }
    @GetMapping("/{ids}")
    public ResponseEntity<EmployeeDTO> getByProjectcode(@PathVariable("ids") Integer Id){
        return new ResponseEntity<>(employeService.getEmployeeCode(Id),HttpStatus.OK);
    }

}
