package com.boot.billingsoftware.controller;

import com.boot.billingsoftware.model.Invoice;
import com.boot.billingsoftware.service.InvoiceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/invoices")
public class InvoiceController {

    private final InvoiceService service;

    public InvoiceController(InvoiceService service) {
        this.service = service;
    }

    // POST /invoices
    @PostMapping
    public Invoice createInvoice(@RequestBody Invoice invoice) {
        return service.generateInvoice(
                invoice.getCustomer(),
                invoice.getItems()
        );
    }

    // GET /invoices
    @GetMapping
    public List<Invoice> getAllInvoices() {
        return service.getAllInvoices();
    }

    // GET /invoices/{id}
    @GetMapping("/{id}")
    public Invoice getInvoiceById(@PathVariable int id) {
        return service.getInvoiceById(id);
    }

    // GET /invoices/customer/{customerId}
    @GetMapping("/customer/{customerId}")
    public List<Invoice> getInvoicesByCustomer(@PathVariable int customerId) {
        return service.getInvoicesByCustomerId(customerId);
    }
}
