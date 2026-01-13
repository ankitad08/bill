package com.boot.billingsoftware.service;

import com.boot.billingsoftware.model.Customer;
import com.boot.billingsoftware.model.Invoice;
import com.boot.billingsoftware.model.InvoiceItem;
import com.boot.billingsoftware.repository.InvoiceRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class InvoiceService {

    private int counter = 1;
    private final InvoiceRepository repository;

    public InvoiceService(InvoiceRepository repository) {
        this.repository = repository;
    }

    // POST /invoices
    public Invoice generateInvoice(Customer customer, List<InvoiceItem> items) {

        double finalAmount = 0;

        for (InvoiceItem item : items) {
            double price =
                    item.getProduct().getPrice() * item.getQuantity();
            double tax =
                    price * item.getProduct().getGstPercentage() / 100;

            item.setPrice(price);
            item.setTaxAmount(tax);
            item.setTotal(price + tax);

            finalAmount += item.getTotal();
        }

        Invoice invoice = new Invoice();
        invoice.setInvoiceId(counter++);
        invoice.setInvoiceDate(new Date());
        invoice.setCustomer(customer);
        invoice.setItems(items);
        invoice.setFinalAmount(finalAmount);

        repository.save(invoice);
        return invoice;
    }

    // GET /invoices
    public List<Invoice> getAllInvoices() {
        return repository.findAll();
    }

    // GET /invoices/{id}
    public Invoice getInvoiceById(int id) {
        return repository.findById(id);
    }

    // GET /invoices/customer/{customerId}
    public List<Invoice> getInvoicesByCustomerId(int customerId) {
        return repository.findByCustomerId(customerId);
    }
}
