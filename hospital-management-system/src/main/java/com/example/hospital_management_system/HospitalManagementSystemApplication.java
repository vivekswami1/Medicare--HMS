package com.example.hospital_management_system;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@RestController
public class HospitalManagementSystemApplication {

	public static void main(String[] args) {
        SpringApplication.run(HospitalManagementSystemApplication.class, args);
	}

    @GetMapping
    public String vivek(){
        return "Hello Vivek";
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

}
