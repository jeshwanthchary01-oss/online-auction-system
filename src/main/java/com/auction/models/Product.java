package com.auction.models;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @com.fasterxml.jackson.annotation.JsonProperty("title")
    private String name;
    
    private String description;
    private String imageUrl;
    private double basePrice;
    
    @com.fasterxml.jackson.annotation.JsonProperty("startTime")
    private LocalDateTime auctionStartTime;
    
    @com.fasterxml.jackson.annotation.JsonProperty("endTime")
    private LocalDateTime auctionEndTime;
    
    private String sellerId;
    
    private String status = "ACTIVE";
    private int renewCount = 0;

    @javax.persistence.Transient
    @com.fasterxml.jackson.annotation.JsonProperty("seller")
    public java.util.Map<String, String> getSellerInfo() {
        java.util.Map<String, String> info = new java.util.HashMap<>();
        info.put("username", sellerId != null ? sellerId : "unknown");
        return info;
    }

    public Product() {
    }

    public Product(String name, String description, String imageUrl, double basePrice, LocalDateTime auctionStartTime, LocalDateTime auctionEndTime, String sellerId) {
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
        this.basePrice = basePrice;
        this.auctionStartTime = auctionStartTime;
        this.auctionEndTime = auctionEndTime;
        this.sellerId = sellerId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public LocalDateTime getAuctionStartTime() {
        return auctionStartTime;
    }

    public void setAuctionStartTime(LocalDateTime auctionStartTime) {
        this.auctionStartTime = auctionStartTime;
    }

    public LocalDateTime getAuctionEndTime() {
        return auctionEndTime;
    }

    public void setAuctionEndTime(LocalDateTime auctionEndTime) {
        this.auctionEndTime = auctionEndTime;
    }

    public String getSellerId() {
        return sellerId;
    }

    public void setSellerId(String sellerId) {
        this.sellerId = sellerId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getRenewCount() {
        return renewCount;
    }

    public void setRenewCount(int renewCount) {
        this.renewCount = renewCount;
    }
}