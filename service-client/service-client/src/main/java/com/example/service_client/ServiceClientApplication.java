package com.example.service_client;

import com.example.service_client.entities.Client;
import com.example.service_client.repositories.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ServiceClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceClientApplication.class, args);
	}

	@Bean
	CommandLineRunner start(ClientRepository clientRepository) {
		return args -> {
			clientRepository.save(new Client(null, "Client 1", 25));
			clientRepository.save(new Client(null, "Client 2", 30));
			clientRepository.save(new Client(null, "Client 3", 40));
		};
	}
}
