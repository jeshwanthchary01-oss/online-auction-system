package com.auction.services;

import com.auction.models.Bid;
import com.auction.models.Product;
import com.auction.repositories.BidRepository;
import com.auction.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuctionService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private BidRepository bidRepository;

    public void placeBid(Long productId, Bid bid) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
        if (LocalDateTime.now().isBefore(product.getAuctionEndTime())) {
            bid.setProduct(product);
            bidRepository.save(bid);
        } else {
            throw new RuntimeException("Auction has ended");
        }
    }

    public List<Bid> getBidsForProduct(Long productId) {
        return bidRepository.findByProductId(productId);
    }

    public Product getWinningBid(Long productId) {
        List<Bid> bids = bidRepository.findByProductId(productId);
        return bids.stream()
                .max((bid1, bid2) -> bid1.getBidAmount().compareTo(bid2.getBidAmount()))
                .map(bid -> bid.getProduct())
                .orElse(null);
    }

    public void startAuction(Product product) {
        product.setAuctionStartTime(LocalDateTime.now());
        product.setAuctionEndTime(LocalDateTime.now().plusHours(1)); // Auction lasts for 1 hour
        productRepository.save(product);
    }
}