package com.configserver.config_serveer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class ConfigServeerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConfigServeerApplication.class, args);
	}

}
