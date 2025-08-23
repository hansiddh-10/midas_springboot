package com.midas.midas.Controller;

import com.midas.midas.model.BalanceResponse;
import com.midas.midas.model.Transaction;
import com.midas.midas.model.depositWithdrawal;
import com.midas.midas.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/entry")
public class balanceController {

    @Autowired
    CustomerService customerService;

    @GetMapping("/getbalance/{request}")
    public BalanceResponse response (@PathVariable int request)
    {
        return customerService.getBalance(request);
    }

    @PostMapping("/sendmoney")
    public ResponseEntity<String> money (@RequestBody Transaction transaction)
    {
        return customerService.transact(transaction);
    }

    @PostMapping("/deposit/")
    public ResponseEntity<String> deposit(@RequestBody depositWithdrawal deposit_withdrawal)
    {
        return customerService.deposit_with(deposit_withdrawal);
    }
}
