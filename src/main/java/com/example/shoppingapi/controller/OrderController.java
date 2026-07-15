package com.example.shoppingapi.controller;

import com.example.shoppingapi.dto.OrderRequest;
import com.example.shoppingapi.model.Order;
import com.example.shoppingapi.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Orders", description = "Place and manage customer orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    @Operation(summary = "List all orders (paginated)")
    public Page<Order> listAll(@PageableDefault(size = 20) Pageable pageable) {
        return orderService.findAll(pageable);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get an order by ID")
    public Order getById(@PathVariable Long id) {
        return orderService.findById(id);
    }

    @GetMapping("/by-email")
    @Operation(summary = "Get orders for a customer by email")
    public Page<Order> byEmail(
            @RequestParam String email,
            @PageableDefault(size = 20) Pageable pageable) {
        return orderService.findByEmail(email, pageable);
    }

    @GetMapping("/by-status")
    @Operation(summary = "Get orders by status")
    public List<Order> byStatus(@RequestParam Order.Status status) {
        return orderService.findByStatus(status);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Place a new order")
    public Order create(@Valid @RequestBody OrderRequest request) {
        return orderService.create(request);
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update order status")
    public Order updateStatus(
            @PathVariable Long id,
            @RequestParam Order.Status status) {
        return orderService.updateStatus(id, status);
    }

    @PostMapping("/{id}/cancel")
    @Operation(summary = "Cancel an order and restore stock")
    public Order cancel(@PathVariable Long id) {
        return orderService.cancel(id);
    }
}
