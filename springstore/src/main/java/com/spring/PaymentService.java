package com.spring;



public class PaymentService {

    private PaymentGateway gateway;

    public PaymentService(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public boolean processPayment(int amount) {
        if (amount <= 0) return false;
        return gateway.charge(amount);
    }
}

