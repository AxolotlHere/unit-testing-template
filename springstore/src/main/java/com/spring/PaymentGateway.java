package com.spring;

public interface PaymentGateway {
    boolean charge(int amount);
}