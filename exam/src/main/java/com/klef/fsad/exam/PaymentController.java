package com.klef.fsad.exam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController
{
    @Autowired
    private PaymentService service;

    // POST
    @PostMapping("/add")
    public String addPayment(@RequestBody Payment p)
    {
        service.addPayment(p);
        return "Payment Added Successfully";
    }

    // GET
    @GetMapping("/all")
    public List<Payment> getAllPayments()
    {
        return service.getAllPayments();
    }
}