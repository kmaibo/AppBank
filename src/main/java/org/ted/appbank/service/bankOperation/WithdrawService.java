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
public class WithdrawService {

    private final AccountRepository accountRepository;
    private final TransactionsRepository transactionsRepository;

    public WithdrawService(AccountRepository accountRepository, TransactionsRepository transactionsRepository) {
        this.accountRepository = accountRepository;
        this.transactionsRepository = transactionsRepository;
    }

    @Transactional
    public void withdraw(long id, BigDecimal amount) {
        Account fromAccount = accountRepository.findById(id).orElseThrow();
        Transactions transactions = new Transactions();

        transactions.setType(TypeTransactions.WITHDRAW);
        transactions.setAmount(amount);
        transactions.setAccount(fromAccount);
        transactions.setFromAccountId(id);

        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        transactionsRepository.save(transactions);
        accountRepository.save(fromAccount);
    }
}
