package org.example.bankings.controller;

import lombok.RequiredArgsConstructor;
import org.example.bankings.controller.dto.RequestAccountForCustomer;
import org.example.bankings.controller.dto.RequestCreateCustomer;
import org.example.bankings.controller.dto.RequestUpdateCustomer;
import org.example.bankings.model.Customer;
import org.example.bankings.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/customer")
public class CustomerController {
    private  final CustomerService service;

    @GetMapping("/{id}")
    public ResponseEntity<Customer> findCustomerById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }
    @GetMapping("/all")
    public ResponseEntity<List<Customer>> findAllCustomers(){
        return ResponseEntity.ok(service.findAll());
    }
    @PostMapping
    public ResponseEntity<Void> create(@RequestBody RequestCreateCustomer customer){
        Customer customerNew=new Customer(customer.getName(),customer.getEmail(),customer.getAge());
        service.create(customerNew);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Long id, @RequestBody RequestUpdateCustomer requestCustomer){
        return ResponseEntity.ok(service.update(id,requestCustomer));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/account")
    public ResponseEntity<Void> addAccountForCustomer(@PathVariable Long id, @RequestBody RequestAccountForCustomer requestAccountForCustomer){
        service.createAccount(requestAccountForCustomer,id);
        return ResponseEntity.noContent().build();
    }
    @DeleteMapping("/{id}/account")
    public ResponseEntity<Void>deleteAccountFromCustomer(@PathVariable Long id,@RequestBody RequestAccountForCustomer requestAccountForCustomer){
        service.deleteAccount(requestAccountForCustomer,id);
        return ResponseEntity.noContent().build();
    }


}
