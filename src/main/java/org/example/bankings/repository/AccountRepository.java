package org.example.bankings.repository;

import org.example.bankings.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,Long> {
     Account findByNumber(String number);
}
