package com.onlinebanking.dto;

import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanApplicationDto {
    private String loanType;
    private BigDecimal amount;
    private Integer durationMonths;
    private String purpose;
    private String remarks;
}
