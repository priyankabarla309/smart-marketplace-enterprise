package com.marketplace.controller;

import com.marketplace.entity.Product;
import com.marketplace.service.ProductService;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @QueryMapping
    public List<Product> products() {
        return service.getAll();
    }

    @QueryMapping
    public List<Product> filter(@Argument double minPrice) {
        return service.filter(minPrice);
    }

    @QueryMapping
    public List<Product> sort() {
        return service.sortByPrice();
    }

    @QueryMapping
    public List<Product> discount(@Argument double percent) {
        return service.applyDiscount(percent);
    }
}
