package com.example.banking.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table(name="accounts",indexes = {@Index(name="idx_account_owner",columnList="owner")})
public class Account {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable=false)
	private String owner;
	@Column(nullable=false)
	private double balance;
	
	@OneToMany(mappedBy = "account",fetch=FetchType.LAZY,cascade=CascadeType.ALL)
	private List<Transaction> transactions = new ArrayList<>();
	
	public Account() {}
	public Account(String owner,double balance) {
		this.owner = owner;
		this.balance = balance;
	}
	public Long getId() {
		return id;
	}
	public String getOwner() {
		return owner;
	}
	public double getBalance() {
		return balance;
	}
	public List<Transaction> getTransactions(){
		return transactions;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	@Override
	public String toString() {
		return String.format("Account [%s, balance=$%.2f]", owner,balance);
	}
}
