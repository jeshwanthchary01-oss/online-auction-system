package com.auction.controllers;

import com.auction.models.Bid;
import com.auction.models.Product;
import com.auction.services.AuctionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auctions")
public class AuctionController {

    @Autowired
    private AuctionService auctionService;

    @Autowired
    private com.auction.services.ProductService productService;

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product savedProduct = productService.addProduct(product);
        return ResponseEntity.ok(savedProduct);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping("/{productId}/bid")
    public ResponseEntity<String> placeBid(@PathVariable Long productId, @RequestBody Bid bid) {
        try {
            auctionService.placeBid(productId, bid);
            return ResponseEntity.ok("Bid placed successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{productId}/bids")
    public List<Bid> getBidsForProduct(@PathVariable Long productId) {
        return auctionService.getBidsForProduct(productId);
    }

    @GetMapping("/{productId}/winner")
    public Product getWinningBid(@PathVariable Long productId) {
        return auctionService.getWinningBid(productId);
    }

    @PostMapping("/start")
    public ResponseEntity<String> startAuction(@RequestBody Product product) {
        auctionService.startAuction(product);
        return ResponseEntity.ok("Auction started successfully");
    }
}
