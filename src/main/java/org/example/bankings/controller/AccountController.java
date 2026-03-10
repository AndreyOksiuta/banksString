package org.example.bankings.controller;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.example.bankings.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
@RequestMapping("/account")
public class AccountController {

    private final AccountService service;

    @PutMapping("/{id}/put")
    public ResponseEntity<Void> putMoney(@PathVariable String id, @RequestParam double sizeMoney) {
        service.addMoney(id, sizeMoney);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/withdraw")
    public ResponseEntity<Void> withdrawMoney(@PathVariable String id, @RequestParam double sizeMoney) {
        service.withdrawMoney(id, sizeMoney);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/send")
    public ResponseEntity<Void> sendMoney(@PathVariable String id, @RequestParam String numberReceiver, @RequestParam double sum) {
        service.sendMoney(id, numberReceiver, sum);
        return ResponseEntity.noContent().build();
    }


}
