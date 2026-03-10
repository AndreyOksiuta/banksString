package org.example.bankings.service;

import lombok.RequiredArgsConstructor;
import org.example.bankings.model.Account;
import org.example.bankings.repository.AccountRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository repository;

    public void addMoney(String number, double sum) {
        repository.findByNumber(number).addMoney(sum);
    }

    public void withdrawMoney(String number, double sum) {
        Account account = repository.findByNumber(number);
        if (account.getBalance() >= sum) {
            account.minusMoney(sum);
        }
    }

    public boolean sendMoney(String numberFrom, String numberTo, double sum) {
        Account account = repository.findByNumber(numberFrom);
        if (account.getBalance() >= sum) {
            account.minusMoney(sum);
            repository.findByNumber(numberTo).addMoney(sum);
            return true;
        } else return false;
    }

}
