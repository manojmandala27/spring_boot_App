package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class FirstStsAppApplication {

	public static void main(String[] args) {
	ConfigurableApplicationContext	 context = SpringApplication.run(FirstStsAppApplication.class, args);
	Emp emp=(Emp)context.getBean(Emp.class);
	System.out.println(emp);
	}

}
