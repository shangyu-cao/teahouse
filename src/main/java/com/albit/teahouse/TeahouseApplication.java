package com.albit.teahouse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class TeahouseApplication {

	public static void main(String[] args) {
		SpringApplication.run(TeahouseApplication.class, args);
	}
//
}
