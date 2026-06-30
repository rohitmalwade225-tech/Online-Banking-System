package com.onlinebanking.service;

import com.onlinebanking.dto.TransferDto;
import com.onlinebanking.entity.*;
import com.onlinebanking.repository.*;
import com.onlinebanking.util.IdGeneratorUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TransactionService {
    private final TransactionRepository txnRepo;
    private final AccountRepository accountRepo;

    public Transaction deposit(Account account, BigDecimal amount, String remarks) {
        account.setBalance(account.getBalance().add(amount));
        accountRepo.save(account);
        return txnRepo.save(Transaction.builder()
            .transactionId(IdGeneratorUtil.generateTransactionId())
            .receiverAccount(account).amount(amount)
            .transactionType(Transaction.TransactionType.DEPOSIT)
            .status(Transaction.TransactionStatus.SUCCESS)
            .balanceAfter(account.getBalance())
            .remarks(remarks != null ? remarks : "Deposit").build());
    }

    public Transaction withdraw(Account account, BigDecimal amount, String remarks) {
        if (account.getBalance().compareTo(amount) < 0)
            throw new RuntimeException("Insufficient balance");
        account.setBalance(account.getBalance().subtract(amount));
        accountRepo.save(account);
        return txnRepo.save(Transaction.builder()
            .transactionId(IdGeneratorUtil.generateTransactionId())
            .senderAccount(account).amount(amount)
            .transactionType(Transaction.TransactionType.WITHDRAWAL)
            .status(Transaction.TransactionStatus.SUCCESS)
            .balanceAfter(account.getBalance())
            .remarks(remarks != null ? remarks : "Withdrawal").build());
    }

    public Transaction transfer(TransferDto dto) {
        Account sender = accountRepo.findByAccountNumber(dto.getFromAccount())
            .orElseThrow(() -> new RuntimeException("Sender account not found"));
        Account receiver = accountRepo.findByAccountNumber(dto.getToAccount())
            .orElseThrow(() -> new RuntimeException("Receiver account not found"));
        if (sender.getStatus() != Account.AccountStatus.ACTIVE)
            throw new RuntimeException("Sender account is not active");
        if (receiver.getStatus() != Account.AccountStatus.ACTIVE)
            throw new RuntimeException("Receiver account is not active");
        if (sender.getBalance().compareTo(dto.getAmount()) < 0)
            throw new RuntimeException("Insufficient balance");
        sender.setBalance(sender.getBalance().subtract(dto.getAmount()));
        receiver.setBalance(receiver.getBalance().add(dto.getAmount()));
        accountRepo.save(sender); accountRepo.save(receiver);
        Transaction.TransactionType type = Transaction.TransactionType.TRANSFER;
        if (dto.getTransferType() != null) {
            try { type = Transaction.TransactionType.valueOf(dto.getTransferType()); } catch (Exception ignored) {}
        }
        return txnRepo.save(Transaction.builder()
            .transactionId(IdGeneratorUtil.generateTransactionId())
            .senderAccount(sender).receiverAccount(receiver)
            .amount(dto.getAmount()).transactionType(type)
            .status(Transaction.TransactionStatus.SUCCESS)
            .balanceAfter(sender.getBalance())
            .remarks(dto.getRemarks() != null ? dto.getRemarks() : "Fund Transfer").build());
    }

    public List<Transaction> getByAccount(Account account) {
        return txnRepo.findBySenderAccountOrReceiverAccountOrderByTransactionDateDesc(account, account);
    }
    public List<Transaction> getAll() { return txnRepo.findAll(); }
}
