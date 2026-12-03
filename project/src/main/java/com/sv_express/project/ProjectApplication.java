package com.sv_express.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication(
    scanBasePackages = {
        "com.sv_express.project",
        "com.sv_user",
        "com.sv_req",
        "com.sv_web"
    }
)
@EntityScan("com.sv_user")
public class ProjectApplication {
    

    public static void main(String[] args) {
	SpringApplication.run(ProjectApplication.class, args);
    }

}
