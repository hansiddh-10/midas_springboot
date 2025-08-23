package com.midas.midas.service;


import com.midas.midas.Entity.Customer;
import com.midas.midas.model.Transaction;
import com.midas.midas.repository.repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class Transactionservice {

    @Autowired
    private repository repo;

     @KafkaListener(topics = "transactions",groupId = "transactGroup")
     public void transact(Transaction transaction)
     {

         Customer customer = repo.findById(transaction.getReceiverId()).orElse(null);

         customer.setBalance(customer.getBalance()+transaction.getAmount());
         repo.save(customer);
         customer = repo.findById(transaction.getSenderId()).orElse(null);
         customer.setBalance(customer.getBalance()-transaction.getAmount());
         repo.save(customer);
     }
}
