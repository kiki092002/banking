package com.example.banking.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.banking.model.Transaction;
import com.example.banking.model.Account;
@Repository
public interface TransactionRepo extends JpaRepository<Transaction,Long> {
	
	
	// join fetch loads accounts and theirs transactions in one query void N+1 problems
	@Query("SELECT a FROM Account a JOIN FETCH a.transactions")
	List<Account> findAllAccountsWithTransaction();

	// cursor pagination use idx_tx_account_id + idx_tx_id 0(1) cost regardless to page depth
	@Query("SELECT t from Transaction t WHERE t.account.id = :accountId AND t.id > :lastSeenId ORDER By t.id ASC LIMIT :limit")
	List<Transaction> findNextPage(@Param("accountId") Long accountId,@Param("lastSeenId")Long lastSeenId,@Param("limit")int limit);
	
	// transaction for 1 account use index idx_tx_account_id
	List<Transaction> findByAccountId(Long accountId);
}

