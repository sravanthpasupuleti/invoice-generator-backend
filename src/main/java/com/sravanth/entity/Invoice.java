package com.sravanth.entity;

import java.time.Instant;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document
public class Invoice {

    @Id
    private String invoiceId;

    private Company company;
    private Billing billing;
    private Shipping shipping;
    private InvoiceDetails invoiceDetails;
    private List<Item> item;
    private String logo;
    private String notes;
    private double tax;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant lastUpdatedAt;

    private String thumbnailUrl;
    private String template;
    private String title;

    @Data
    public static class Company{
        private String name;
        private String phone;
        private String address;
    }

    @Data
    public static class Billing{
        private String name;
        private String phone;
        private String address;
    }

    @Data
    public static class Shipping{
        private String name;
        private String phone;
        private String address;
    }

    @Data
    public static class InvoiceDetails{
        private String number;
        private String date;
        private String dueDate;
    }

    @Data
    public static class Item{
        private String name;
        private Integer quantity;
        private Double amount;
        private String discription;
    }
}
