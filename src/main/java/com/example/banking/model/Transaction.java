package com.example.banking.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
@Table(name="transactions", indexes = {
		@Index(name="idx_tx_account_id",columnList="account_id"),
		@Index(name="idx_tx_id",columnList="id"),
		@Index(name="idx_tx_created_at",columnList="created_at"),
})
public class Transaction {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="account_id",nullable=false)
	private Account account;
	@Column(nullable=false)
	private double amount;
	@Column(nullable=false)
	private String type;
	@Column(nullable=false)
	private LocalDateTime createdAt = LocalDateTime.now();
	
	public Transaction() {}
	public Transaction(Account account,double amount, String type) {
		this.account = account;
		this.amount= amount;
		this.type=type;
	}
	public Long getId() {
		return id;
	}
	public double  getAmount() {
		return amount;
	}
	public String getType() {
		return type;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
}
