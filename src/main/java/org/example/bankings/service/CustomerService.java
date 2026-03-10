package org.example.bankings.service;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.bankings.controller.dto.RequestAccountForCustomer;
import org.example.bankings.controller.dto.RequestUpdateCustomer;
import org.example.bankings.model.Account;
import org.example.bankings.model.Customer;
import org.example.bankings.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerService {

private final CustomerRepository repository;

    public Customer findById(Long id){
        return repository.getById(id);
    }
    public List<Customer> findAll(){
        return repository.findAll();
    }
    public void create(Customer customer){
        repository.save(customer);
    }
    public Customer update(Long id, RequestUpdateCustomer requestUpdateCustomer){
        Customer customer=repository.findById(id).get();
        customer.setName(requestUpdateCustomer.getName());
        customer.setEmail(requestUpdateCustomer.getEmail());
        return repository.save(customer);
    }
    public void delete(Long id){
        Customer customer=findById(id);
        repository.delete(customer);
    }
    public void createAccount(RequestAccountForCustomer requestAccountForCustomer, Long id){
        Account account=new Account(requestAccountForCustomer.getCurrency(),findById(id));
       repository.findById(id).get().getAccounts().add(account);
    }
    public void deleteAccount(RequestAccountForCustomer requestAccountForCustomer,Long id){
        Account account=new Account(requestAccountForCustomer.getCurrency());
        repository.findById(id).get().getAccounts().remove(account);
    }

}
