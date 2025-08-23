package com.midas.midas.service;

import com.midas.midas.Client.IncentiveClient;
import com.midas.midas.Entity.Customer;
import com.midas.midas.model.BalanceResponse;
import com.midas.midas.model.Transaction;
import com.midas.midas.model.depositWithdrawal;
import com.midas.midas.repository.repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Objects;


@Service
public class CustomerService {

    @Autowired
    private  repository repo;
    @Autowired
    private  KafkaTemplate<String,Transaction> kafkaTemplate;
    @Autowired
    private IncentiveClient incentiveClient;


    public BalanceResponse getBalance(int request) {


        Customer customer = repo.findById(request).orElse(null);

        return BalanceResponse.builder()
                .balance(customer.getBalance())
                .name(customer.getName())
                .build();


    }

    public ResponseEntity<String> transact(Transaction transaction) {

        Customer customer=repo.findById(transaction.getSenderId()).orElse(null);
        if(customer==null)
        {
            return new ResponseEntity<String>("no such customer with sender id",HttpStatus.BAD_REQUEST);
        }

        if(customer.getBalance()< transaction.getAmount())
        {
            return new ResponseEntity<String>("no such balance",HttpStatus.BAD_REQUEST);
        }


        Customer custome=repo.findById(transaction.getReceiverId()).orElse(null);
        if(custome==null)
        {
            return new ResponseEntity<String>("no such customer with receiver id",HttpStatus.BAD_REQUEST);
        }


        kafkaTemplate.send("transactions",transaction);

        return new ResponseEntity<String>("sent transaction",HttpStatus.OK);

    }


    public  ResponseEntity<String> deposit_with(depositWithdrawal depositWithdrawal) {

        Customer customer= repo.findById(depositWithdrawal.getId()).orElse(null);
        if(Objects.equals(depositWithdrawal.getType(), "withdraw"))
        {



            if(customer.getBalance()< depositWithdrawal.getAmount()){
            customer.setBalance(customer.getBalance()- depositWithdrawal.getAmount());

            repo.save(customer);
            return new ResponseEntity<String>("amount withdrawn", HttpStatus.OK);
        }

            return new ResponseEntity<String>("large funds to withdraw", HttpStatus.BAD_REQUEST);

        }

        if(Objects.equals(depositWithdrawal.getType(), "deposit"))
        {
            float bonus= incentiveClient.getBonus(depositWithdrawal.getAmount());
            customer.setBalance(customer.getBalance()+bonus+ depositWithdrawal.getAmount());
            repo.save(customer);
        }

        return ResponseEntity.badRequest().build();

    }
}
