package com.midas.midas.model;



import lombok.*;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BalanceResponse {
    private String name;
    private float balance;

}


