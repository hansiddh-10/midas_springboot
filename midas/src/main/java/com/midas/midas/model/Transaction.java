package com.midas.midas.model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Transaction {
    private int senderId;
    private int receiverId;
    private float amount;
}
