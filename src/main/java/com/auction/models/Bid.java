package com.auction.models;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Bid {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Double bidAmount;
    
    @javax.persistence.ManyToOne
    @javax.persistence.JoinColumn(name = "product_id")
    private Product product;
    
    private Long bidderId;
    private LocalDateTime bidTime;

    public Bid() {
    }

    public Bid(Long id, Double bidAmount, Product product, Long bidderId, LocalDateTime bidTime) {
        this.id = id;
        this.bidAmount = bidAmount;
        this.product = product;
        this.bidderId = bidderId;
        this.bidTime = bidTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getBidAmount() {
        return bidAmount;
    }

    public void setBidAmount(Double bidAmount) {
        this.bidAmount = bidAmount;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Long getBidderId() {
        return bidderId;
    }

    public void setBidderId(Long bidderId) {
        this.bidderId = bidderId;
    }

    public LocalDateTime getBidTime() {
        return bidTime;
    }

    public void setBidTime(LocalDateTime bidTime) {
        this.bidTime = bidTime;
    }
}