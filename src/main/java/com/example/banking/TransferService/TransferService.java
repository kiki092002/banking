package com.example.banking.TransferService;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.banking.Repository.AccountRepository;
import com.example.banking.Repository.TransactionRepo;
import com.example.banking.model.Account;
import com.example.banking.model.Transaction;

import jakarta.transaction.Transactional;

@Service
public class TransferService {
	private final AccountRepository accrepo;
	private final TransactionRepo txrepo;
	
	public TransferService(AccountRepository accrepo, TransactionRepo txrepo) {
		this.accrepo = accrepo;
		this.txrepo = txrepo;
	}
	
	// if anything fails, the whole thing rolls back - no partial transfer 
	@Transactional // everything inside is one ACID transaction
	public String transfer(Long fromId,Long toId,double amount) {
		Account from = accrepo.findByIdWithLock(fromId).orElseThrow(()-> new RuntimeException("account not found"+fromId));
		Account to = accrepo.findByIdWithLock(toId).orElseThrow(()-> new RuntimeException("account not found"+toId));
		
		if(from.getBalance() < amount) {
			throw new RuntimeException(String.format("Insufficient fund . %s has $%.2f, tried to transafer $%.2f" , from.getOwner(),from.getBalance(),amount));
		}
		from.setBalance(from.getBalance()-amount);
		to.setBalance(to.getBalance()+amount);
		txrepo.save(new Transaction(from,amount,"DEBIT"));
		txrepo.save(new Transaction(to,amount,"CREIT"));
		
		return String.format("Transferred $%.2f from %s to %s",amount,from.getOwner(), to.getOwner());
	}
	
	@Transactional
	public Account createAccount(String owner,double initalBalance) {
		return accrepo.save(new Account(owner,initalBalance));
	}
	
	public List<Account> getAllAccounts(){
		return accrepo.findAll();
	}
	
	public Account getAccount(Long id) {
		return accrepo.findById(id).orElseThrow(()->new RuntimeException("account not found"+id));
	}
	
	public List<Account> getAllAccountsWithTransactions(){
		return txrepo.findAllAccountsWithTransaction();
	}
	
	public List<Transaction> getTransactionPage(Long id, Long lastseenId, int pageSize){
		return txrepo.findNextPage(id, lastseenId, pageSize);
	}
	public List<Transaction> getTransactions(long accountId){
		return txrepo.findByAccountId(accountId);
	}
}
