package com.boot.billingsoftware.repository;

import com.boot.billingsoftware.model.Invoice;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InvoiceRepository {

    private final List<Invoice> invoices = new ArrayList<>();

    public void save(Invoice invoice) {
        invoices.add(invoice);
    }

    public List<Invoice> findAll() {
        return invoices;
    }

    public Invoice findById(int id) {
        return invoices.stream()
                .filter(i -> i.getInvoiceId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Invoice> findByCustomerId(int customerId) {
        List<Invoice> result = new ArrayList<>();
        for (Invoice i : invoices) {
            if (i.getCustomer().getId() == customerId) {
                result.add(i);
            }
        }
        return result;
    }
}
