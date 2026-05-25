package org.ted.appbank.service;

import org.springframework.stereotype.Service;
import org.ted.appbank.model.Transactions;
import org.ted.appbank.repostory.TransactionsRepository;

import java.util.List;

@Service
public class TransactionsService {

    private final TransactionsRepository transactionsRepository;

    public TransactionsService(TransactionsRepository transactionsRepository) {
        this.transactionsRepository = transactionsRepository;
    }

    public List<Transactions> findAllByAccountId(long accountId) {
        return transactionsRepository.findAllByAccountId(accountId);
    }

    public Transactions create(Transactions transactions) {
        return transactionsRepository.save(transactions);
    }

    public void delete(long id) {
        transactionsRepository.deleteById(id);
    }
}
