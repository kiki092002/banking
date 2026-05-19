package com.example.banking;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.banking.TransferService.TransferService;

@Component
public class DataInitializer implements CommandLineRunner {
	private final TransferService transferService;
	
	public DataInitializer(TransferService transferService) {
		this.transferService = transferService;
	}
	
	@Override
	public void run(String... args) {
		transferService.createAccount("Nga",1000.00);
		transferService.createAccount("Sean",500.00);
		transferService.createAccount("Gem", 500.00);
		
	}
}
