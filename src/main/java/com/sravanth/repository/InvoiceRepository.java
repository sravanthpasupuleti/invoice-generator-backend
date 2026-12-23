package com.sravanth.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sravanth.entity.Invoice;

public interface InvoiceRepository extends MongoRepository<Invoice, String>{

}
