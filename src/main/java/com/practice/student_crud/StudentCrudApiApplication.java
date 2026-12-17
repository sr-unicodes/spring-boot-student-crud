package com.practice.student_crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication
public class StudentCrudApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentCrudApiApplication.class, args);
	}

}
