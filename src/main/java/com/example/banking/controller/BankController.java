package com.example.banking.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.banking.TransferService.TransferService;
import com.example.banking.model.Account;
import com.example.banking.model.Transaction;

@RestController
@RequestMapping("api/accounts")
public class BankController {
	private final TransferService transferService;
	
	public BankController(TransferService transferService) {
		this.transferService = transferService;
	}
	@GetMapping
	public List<Account> getAllAcounts(){
		return transferService.getAllAccounts();
	}
	@GetMapping("/{id}")
	public Account getAccount(@PathVariable Long id) {
		return transferService.getAccount(id);
	}
	@PostMapping
	public Account createAccount(@RequestBody Map<String,Object> body) {
		String owner = (String) body.get("owner");
		double balance = ((Number) body.get("balance")).doubleValue();
		return transferService.createAccount(owner,balance);
	}
	@PostMapping("/transfer")
	public ResponseEntity<String> transfer(@RequestBody Map<String,Object> body){
		try {
			Long fromId = ((Number) body.get("fromId")).longValue();
			Long toId = ((Number) body.get("toId")).longValue();
			double amount = ((Number) body.get("amount")).doubleValue();
			String result = transferService.transfer(fromId, toId, amount);
			return ResponseEntity.ok(result);

		}catch (RuntimeException e ) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	@GetMapping("/with-transactions")
	public List<Account> getAllWithTransactions(){
		return transferService.getAllAccountsWithTransactions();
	}
	@GetMapping("/{id}/transactions")
	public List<Transaction> getTransactions(@PathVariable Long id){
		return transferService.getTransactions(id);
	}
	@GetMapping("/{id}/transactions/page")
	public List<Transaction> getTransactionPage(@PathVariable Long id, @RequestParam(defaultValue="0") Long lastSeenId, @RequestParam(defaultValue="10") int pageSize){
		return transferService.getTransactionPage(id, lastSeenId, pageSize);
	}
}
