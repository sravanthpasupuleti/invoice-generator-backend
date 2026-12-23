package com.sravanth.service.impl;

import org.springframework.stereotype.Service;

import com.sravanth.entity.Invoice;
import com.sravanth.repository.InvoiceRepository;
import com.sravanth.service.InvoiceService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService{

    private final InvoiceRepository invoiceRepository;

    @Override
    public Invoice saveInvoice(Invoice invoice) {
        return invoiceRepository.save(invoice);
    }

    @Override
    public void deleteInvoice(String invoiceId) {
        
    }

}
