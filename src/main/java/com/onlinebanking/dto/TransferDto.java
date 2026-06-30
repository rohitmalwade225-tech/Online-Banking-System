package com.onlinebanking.dto;

import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferDto {
    private String fromAccount;
    private String toAccount;
    private BigDecimal amount;
    private String transferType;
    private String remarks;
    private String upiId;
}
