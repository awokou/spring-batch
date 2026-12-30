package com.server.springbatch.entity;

import com.server.springbatch.enums.AccountType;
import com.server.springbatch.enums.TransactionStatus;
import com.server.springbatch.enums.TransactionType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankAccount {

    @Id
    private String id;

    private BigDecimal balance;

    private Instant createdAt;

    private String customerId;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    private String currency;

    public void apply(AccountTransaction tx) {
        if (tx.getStatus() == TransactionStatus.EXECUTED) {
            balance = tx.getType() == TransactionType.CREDIT
                    ? balance.add(tx.getAmount())
                    : balance.subtract(tx.getAmount());
        }
    }
}
