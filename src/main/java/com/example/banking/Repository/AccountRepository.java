package com.example.banking.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.banking.model.Account;

import jakarta.persistence.LockModeType;
@Repository
public interface AccountRepository extends JpaRepository<Account,Long> {
	
	// locks for the row so no other transaction can touch it
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT a FROM Account a WHERE a.id = :id")
	Optional<Account> findByIdWithLock(Long id);

}
