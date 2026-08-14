package com.jsp.SpringBootCRUD;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootCrudApplication {

	public static void main(String[] args) {
		System.out.println("Java version: " + System.getProperty("java.version"));
		System.out.println("Java runtime: " + System.getProperty("java.runtime.version"));
		System.out.println("Java home: " + System.getProperty("java.home"));
		SpringApplication.run(SpringBootCrudApplication.class, args);
	}
}