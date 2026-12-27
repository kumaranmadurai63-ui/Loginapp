package com.example.loginapp;

import com.example.loginapp.entity.User;
import com.example.loginapp.repository.UserRepository;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class LoginappApplication {

	public static void main(String[] args) {
		SpringApplication.run(
				LoginappApplication.class, args
		);
	}

	@Bean
	CommandLineRunner createDemoUser(UserRepository repository) {

		return args -> {

			if (repository.findByUsername("admin").isEmpty()) {

				User user = new User();

				user.setUsername("admin");

				BCryptPasswordEncoder encoder =
						new BCryptPasswordEncoder();

				user.setPassword(
						encoder.encode("admin123")
				);

				repository.save(user);
			}
		};
	}
}
