package org.ted.appbank.repostory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.ted.appbank.model.Card;


public interface CardRepository extends JpaRepository<Card, Long> {

    Card findByNumber(String number);


}
