package com.onlinebanking.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class IdGeneratorUtil {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    public static String generateCustomerId() {
        return "CUST" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) +
            String.format("%04d", (int)(Math.random() * 9999));
    }
    public static String generateAccountNumber() {
        return String.format("%016d", (long)(Math.random() * 9_000_000_000_000_000L + 1_000_000_000_000_000L));
    }
    public static String generateTransactionId() {
        return "TXN" + LocalDateTime.now().format(FMT) + String.format("%04d", (int)(Math.random() * 9999));
    }
    public static String generateLoanId() {
        return "LN" + LocalDateTime.now().format(FMT);
    }
    public static String generateCardNumber() {
        return String.format("4%015d", (long)(Math.random() * 999_999_999_999_999L));
    }
    public static String generateEmployeeId() {
        return "EMP" + String.format("%04d", (int)(Math.random() * 9999 + 1000));
    }
    public static String generateBranchId() {
        return "BR" + String.format("%03d", (int)(Math.random() * 999 + 1));
    }
    public static String generateCVV() {
        return String.format("%03d", (int)(Math.random() * 999 + 100));
    }
}
