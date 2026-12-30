package com.server.springbatch.entity;

import com.server.springbatch.enums.TransactionStatus;
import com.server.springbatch.enums.TransactionType;
import lombok.Builder;
import java.math.BigDecimal;
import java.time.LocalDate;

@Builder
public record CsvRow(
        String id,
        String accountId,
        LocalDate date,
        BigDecimal amount,
        String currency,
        TransactionType type,
        TransactionStatus status
) {
    public static final String HEADER = "id,accountId,date,amount,currency,type,status";
}
