package com.server.springbatch.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.server.springbatch.enums.TransactionStatus;
import com.server.springbatch.enums.TransactionType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountTransaction {

    @Id
    private String id;

    private LocalDate date;

    private BigDecimal amount;

    private String currency;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    @ManyToOne
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private BankAccount account;


    public AccountTransaction(CsvRow r, BankAccount account) {
        this.id = r.id();
        this.date = r.date();
        this.amount = r.amount();
        this.currency = r.currency();
        this.type = r.type();
        this.status = r.status();
        this.account = account;
    }
}
