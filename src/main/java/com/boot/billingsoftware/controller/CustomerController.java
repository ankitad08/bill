package com.boot.billingsoftware.controller;

import com.boot.billingsoftware.model.Customer;
import com.boot.billingsoftware.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    public String addCustomer(@RequestBody Customer customer) {
        service.addCustomer(customer);
        return "Customer Added";
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return service.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable int id) {
        return service.getCustomerById(id);
    }
}
