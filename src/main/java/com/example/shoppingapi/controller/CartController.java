package com.example.shoppingapi.controller;

import com.example.shoppingapi.dto.CartItemRequest;
import com.example.shoppingapi.model.Cart;
import com.example.shoppingapi.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@Tag(name = "Cart", description = "Manage shopping cart by session ID")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    @Operation(summary = "Get or create a cart for the given session")
    public Cart getCart(
            @Parameter(description = "Unique session identifier", required = true)
            @RequestHeader("X-Session-Id") String sessionId) {
        return cartService.getOrCreateCart(sessionId);
    }

    @PostMapping("/items")
    @Operation(summary = "Add a product to the cart")
    public Cart addItem(
            @RequestHeader("X-Session-Id") String sessionId,
            @Valid @RequestBody CartItemRequest request) {
        return cartService.addItem(sessionId, request);
    }

    @PutMapping("/items/{itemId}")
    @Operation(summary = "Update item quantity (set to 0 to remove)")
    public Cart updateItem(
            @RequestHeader("X-Session-Id") String sessionId,
            @PathVariable Long itemId,
            @RequestParam @Min(0) int quantity) {
        return cartService.updateItem(sessionId, itemId, quantity);
    }

    @DeleteMapping("/items/{itemId}")
    @Operation(summary = "Remove an item from the cart")
    public Cart removeItem(
            @RequestHeader("X-Session-Id") String sessionId,
            @PathVariable Long itemId) {
        return cartService.removeItem(sessionId, itemId);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Clear all items from the cart")
    public void clearCart(@RequestHeader("X-Session-Id") String sessionId) {
        cartService.clearCart(sessionId);
    }
}
