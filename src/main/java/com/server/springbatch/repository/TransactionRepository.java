package com.server.springbatch.repository;

import com.server.springbatch.entity.AccountTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<AccountTransaction,String> {
}
