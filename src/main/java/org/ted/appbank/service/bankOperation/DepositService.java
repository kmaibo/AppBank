package org.ted.appbank.service.bankOperation;

import org.springframework.stereotype.Service;
import org.ted.appbank.enums.TypeTransactions;
import org.ted.appbank.model.Account;
import org.ted.appbank.model.Transactions;
import org.ted.appbank.repostory.AccountRepository;
import org.ted.appbank.repostory.TransactionsRepository;

import javax.transaction.Transactional;
import java.math.BigDecimal;

@Service
public class DepositService {

    private AccountRepository accountRepository;
    private TransactionsRepository transactionsRepository;
    public DepositService(AccountRepository accountRepository, TransactionsRepository transactionsRepository) {
        this.accountRepository = accountRepository;
        this.transactionsRepository = transactionsRepository;
    }

    @Transactional
    public void deposit(long id, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        Account dep =  accountRepository.findById(id).orElseThrow();
        Transactions transactions = new Transactions();
        transactions.setType(TypeTransactions.DEPOSIT);
        transactions.setAmount(amount);
        transactions.setAccount(dep);
        transactions.setFromAccountId(id);
        dep.setBalance(dep.getBalance().add(amount));
        accountRepository.save(dep);
        transactionsRepository.save(transactions);
    }
}
