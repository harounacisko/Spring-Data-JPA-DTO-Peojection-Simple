package org.hrn.jpa.controller;

import org.hrn.jpa.dto.Invoice;
import org.hrn.jpa.repository.CustomerOrderRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/invoice")
public class InvoiceController {
    private final CustomerOrderRepository customerOrderRepository;

    public InvoiceController(CustomerOrderRepository customerOrderRepository) {
        this.customerOrderRepository = customerOrderRepository;
    }

    @GetMapping("/{id}")
    public Invoice getInvoiceByCustomerId(@PathVariable("id") Long id){
        return customerOrderRepository.getInvoiceByCustomerId(id);
    }

    @GetMapping
    public List<Invoice> getTopTen(){
        return customerOrderRepository.getTopTen();
    }
}
