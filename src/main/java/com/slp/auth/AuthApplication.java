package com.slp.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AuthApplication {

	public static void main(String[] args) {
		System.out.println(
				"JWT_SECRET exists: " +
						(System.getenv("JWT_SECRET") != null)
		);
		SpringApplication.run(AuthApplication.class, args);

	}

}
