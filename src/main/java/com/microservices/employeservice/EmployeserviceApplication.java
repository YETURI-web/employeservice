package com.microservices.employeservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
@EnableEurekaServer
public class EmployeserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeserviceApplication.class, args);
	}

}
