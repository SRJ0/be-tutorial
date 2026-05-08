package com.example.betutorial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class BeTutorialApplication {

	public static void main(String[] args) {
		SpringApplication.run(BeTutorialApplication.class, args);
	}

}
