package com.manju.shoppingcart_mcp.tools;

import com.manju.shoppingcart_mcp.entity.CartItem;
import com.manju.shoppingcart_mcp.repository.CartRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ShoppingCartMcpService {
    private CartRepository cartRepository;

    public ShoppingCartMcpService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }
private static final Map<String,Double> PRODUCTS = Map.of("iPhone",79999.0,"MacBook Air",129999.0,"Boat Airdopes",1999.0);

    @Tool(name="addToCart",description = "Add a product to the shopping cart. If the product already exists, it updates the quantity.")
    public String addToCart(@ToolParam String productName,@ToolParam int quantity) {
      if (!PRODUCTS.containsKey(productName)) {
          return "Product not found";
      }
     Double price= PRODUCTS.get(productName);
    CartItem cartItem= cartRepository.findProductById(productName);
    if(cartItem==null){
        cartItem= new CartItem();
        cartItem.setProductId(productName);
        cartItem.setProductName(productName);
        cartItem.setQuantity(quantity);
    }
    else{
        cartItem.setQuantity(cartItem.getQuantity()+quantity);
    }
    cartItem.setPrice(cartItem.getQuantity()*price);
    cartRepository.save(cartItem);
    return quantity +" " +productName +" added to Cart. Total price is: "+ cartItem.getPrice();
  }

  @Tool(name="removeCart", description = "Remove a product from the shopping cart.")
  public String removeCart(@ToolParam String productName){
      cartRepository.deleteByProductId(productName);
      return productName +"removed from cart.";
  }

  @Tool(name="getCarts", description = "Retrieve the current shopping cart items.")
  public List<CartItem> getCarts(){
      return cartRepository.findAll();
  }


  @Tool(name="getCartTotal", description = "Calculate the total price of items in the shopping cart.")
  public double getCartTotal(){
      return cartRepository.findAll().stream().mapToDouble(CartItem::getPrice).sum();
  }
}

