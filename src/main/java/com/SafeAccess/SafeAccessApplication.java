package com.SafeAccess;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class SafeAccessApplication {

	public static void main(String[] args) {
		SpringApplication.run(SafeAccessApplication.class, args);
	}
//		@Bean
//		public PasswordEncoder getPasswordEncoder(){
//		return new BCryptPasswordEncoder();
//		}

}
