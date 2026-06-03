package com.re.bai05.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckoutRequest {
    private String orderCode;
    private Double amount;
}
