package com.incentive.incentive.service;


import org.springframework.stereotype.Service;

@Service
public class IncentiveService {

   private  float bonus=0;
    public  float getBonus(float deposit) {

        if (deposit>=1000.0)
        {
             bonus=deposit/10;
             return  bonus;
        }
        return bonus;
    }
}
