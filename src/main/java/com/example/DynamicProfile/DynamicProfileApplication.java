package com.example.DynamicProfile;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;


@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class DynamicProfileApplication {

	public static void main(String[] args) {
		SpringApplication.run(DynamicProfileApplication.class, args);
	}

}
