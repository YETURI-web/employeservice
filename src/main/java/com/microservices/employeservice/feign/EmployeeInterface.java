package com.microservices.employeservice.feign;

import com.microservices.employeservice.model.Project;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("PROJECT-SERVICE")
public interface EmployeeInterface {
    @GetMapping("/projects/{getProjectCode}")
    Project getByProjectcode(@PathVariable("getProjectCode") Long projectCode);


}
