package com.example.shoppingapi.config;

import com.example.shoppingapi.model.Category;
import com.example.shoppingapi.model.Product;
import com.example.shoppingapi.repository.CategoryRepository;
import com.example.shoppingapi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@Profile("!test")
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (categoryRepository.count() > 0) return;

        Category electronics = save(new Category(null, "Electronics", "Gadgets, devices, and accessories", null));
        Category clothing   = save(new Category(null, "Clothing",    "Apparel and fashion",                null));
        Category books      = save(new Category(null, "Books",       "Printed and digital books",          null));
        Category home       = save(new Category(null, "Home & Garden","Furniture and home improvement",    null));

        productRepository.saveAll(List.of(
            product("Wireless Headphones",   "Premium noise-cancelling headphones",  new BigDecimal("149.99"), 50, electronics),
            product("Mechanical Keyboard",   "Compact TKL with RGB backlighting",    new BigDecimal("89.99"),  30, electronics),
            product("USB-C Hub 7-in-1",      "Expand your laptop connectivity",      new BigDecimal("39.99"), 100, electronics),
            product("Running Shoes",         "Lightweight with cushioned sole",       new BigDecimal("74.99"),  40, clothing),
            product("Merino Wool Sweater",   "Soft and breathable for all seasons",  new BigDecimal("59.99"),  60, clothing),
            product("Denim Jacket",          "Classic slim-fit design",              new BigDecimal("89.99"),  25, clothing),
            product("Clean Code",            "Robert C. Martin — software craftsmanship", new BigDecimal("34.99"), 80, books),
            product("The Pragmatic Programmer","Hunt & Thomas — timeless advice",    new BigDecimal("29.99"),  70, books),
            product("Designing Data-Intensive Applications","Martin Kleppmann",      new BigDecimal("49.99"),  45, books),
            product("Standing Desk",         "Motorised sit-stand desk, 140 cm",    new BigDecimal("499.99"), 10, home),
            product("Bamboo Desk Organiser", "Eco-friendly compartment tray",        new BigDecimal("24.99"),  90, home)
        ));
    }

    private Category save(Category c) {
        return categoryRepository.save(c);
    }

    private Product product(String name, String desc, BigDecimal price, int stock, Category category) {
        Product p = new Product();
        p.setName(name);
        p.setDescription(desc);
        p.setPrice(price);
        p.setStockQuantity(stock);
        p.setCategory(category);
        p.setActive(true);
        return p;
    }
}
