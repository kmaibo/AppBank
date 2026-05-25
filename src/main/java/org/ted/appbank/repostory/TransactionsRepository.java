package org.ted.appbank.repostory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.ted.appbank.model.Transactions;


import java.util.List;

public interface TransactionsRepository extends JpaRepository<Transactions, Long> {

    List<Transactions> findAllByAccountId(long accountId);

}
