package com.sravanth.service;

import com.sravanth.entity.Invoice;

public interface InvoiceService {

    Invoice saveInvoice(Invoice invoice);

    void deleteInvoice(String invoiceId);
}
