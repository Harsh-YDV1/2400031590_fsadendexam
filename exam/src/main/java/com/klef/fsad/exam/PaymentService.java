package com.klef.fsad.exam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService 
{
    @Autowired
    private PaymentRepository repo;

    public Payment addPayment(Payment p)
    {
        return repo.save(p);
    }

    public List<Payment> getAllPayments()
    {
        return repo.findAll();
    }
}