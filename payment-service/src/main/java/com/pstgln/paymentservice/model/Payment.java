package com.pstgln.paymentservice.model;

import lombok.Getter;

@Getter
public class Payment {

    private Long id;
    private Long userId;
    private Long productId;
    private String cardNumber;

}
