package com.example.SpringIOC;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.ui.ModelMap;

@SpringBootApplication
public class SpringIocApplication {

	@Bean
	public ModelMap modelMap(){
		return new ModelMap();
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringIocApplication.class, args);
	}

}
