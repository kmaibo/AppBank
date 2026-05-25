package org.ted.appbank.service;

import org.springframework.stereotype.Service;
import org.ted.appbank.model.Account;
import org.ted.appbank.model.Card;
import org.ted.appbank.repostory.AccountRepository;
import org.ted.appbank.repostory.CardRepository;

@Service
public class CardService {

    private final CardRepository cardRepository;
    private final AccountRepository accountRepository;

    public CardService(CardRepository cardRepository,AccountRepository accountRepository) {
        this.cardRepository = cardRepository;
        this.accountRepository = accountRepository;
    }

    public Card create(Card card, long accountId) {
        Account account = accountRepository.findById(accountId).orElse(null);
        card.setAccount(account);
        card.setBalance(accountRepository.findById(accountId).get().getBalance());
        return cardRepository.save(card);
    }

    public void delete(long id) {
        cardRepository.deleteById(id);
    }

    public Card findByNumber(String number) {
        return cardRepository.findByNumber(number);
    }


}
