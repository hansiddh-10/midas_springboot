package com.incentive.incentive.Controller;


import com.incentive.incentive.service.IncentiveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/incentive")
public class IncentiveController {


    @Autowired
    IncentiveService incentiveService;

    @GetMapping("/depositamount/{deposit}")
    public float deposit(@PathVariable float deposit){
        return incentiveService.getBonus(deposit);
    }
}
