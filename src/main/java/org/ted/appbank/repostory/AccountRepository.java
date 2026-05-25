package org.ted.appbank.repostory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.ted.appbank.model.Account;


public interface AccountRepository extends JpaRepository<Account, Long> {

    Account findByPhone(String phone);
}
