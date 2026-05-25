-- Create database if not exists
CREATE DATABASE IF NOT EXISTS auction_db;
USE auction_db;

-- User Table
CREATE TABLE IF NOT EXISTS user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    contact_info VARCHAR(255)
);

-- Product Table
CREATE TABLE IF NOT EXISTS product (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    image_url VARCHAR(500),
    base_price DOUBLE NOT NULL,
    auction_start_time DATETIME,
    auction_end_time DATETIME,
    seller_id VARCHAR(255)
);

-- Bid Table
CREATE TABLE IF NOT EXISTS bid (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    bid_amount DOUBLE NOT NULL,
    product_id BIGINT,
    bidder_id BIGINT,
    bid_time DATETIME,
    FOREIGN KEY (product_id) REFERENCES product(id)
);
