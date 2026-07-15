package com.example.shoppingapi.controller;

import com.example.shoppingapi.dto.ProductRequest;
import com.example.shoppingapi.model.Product;
import com.example.shoppingapi.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Products", description = "Manage products in the catalog")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    @Operation(summary = "List all active products (paginated)")
    public Page<Product> listAll(@PageableDefault(size = 20) Pageable pageable) {
        return productService.findAll(pageable);
    }

    @GetMapping("/search")
    @Operation(summary = "Search products by name or description")
    public Page<Product> search(
            @Parameter(description = "Search query") @RequestParam String q,
            @PageableDefault(size = 20) Pageable pageable) {
        return productService.search(q, pageable);
    }

    @GetMapping("/price-range")
    @Operation(summary = "Filter products by price range")
    public List<Product> byPriceRange(
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {
        return productService.findByPriceRange(min, max);
    }

    @GetMapping("/category/{categoryId}")
    @Operation(summary = "List products by category (paginated)")
    public Page<Product> byCategory(
            @PathVariable Long categoryId,
            @PageableDefault(size = 20) Pageable pageable) {
        return productService.findByCategory(categoryId, pageable);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a product by ID")
    public Product getById(@PathVariable Long id) {
        return productService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new product")
    public Product create(@Valid @RequestBody ProductRequest request) {
        return productService.create(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing product")
    public Product update(@PathVariable Long id, @Valid @RequestBody ProductRequest request) {
        return productService.update(id, request);
    }

    @PatchMapping("/{id}/stock")
    @Operation(summary = "Adjust product stock (positive to add, negative to subtract)")
    public Product adjustStock(@PathVariable Long id, @RequestParam int delta) {
        return productService.updateStock(id, delta);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Soft-delete a product (marks as inactive)")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }
}
