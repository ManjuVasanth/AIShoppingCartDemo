package com.manju.shoppingcart_mcp;

import com.manju.shoppingcart_mcp.tools.ShoppingCartMcpService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class ShoppingcartMcpApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShoppingcartMcpApplication.class, args);
	}

	@Bean
	public List<ToolCallback> shoppingCartToolCallBack(ShoppingCartMcpService cartMcpService){
		return List.of(ToolCallbacks.from(cartMcpService));
	}

}
