package com.manju.shoppingcart_mcp.repository;

import com.manju.shoppingcart_mcp.entity.CartItem;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CartRepository extends MongoRepository<CartItem,String> {
    CartItem findProductById(String productId);
    void deleteByProductId(String productId);
}
