package com.marketplace.service;

import com.marketplace.entity.Product;
import com.marketplace.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public List<Product> filter(double minPrice) {
        Predicate<Product> p = x -> x.getPrice() > minPrice;
        return repo.findAll().stream().filter(p).toList();
    }

    public List<Product> sortByPrice() {
        return repo.findAll()
                .stream()
                .sorted(java.util.Comparator.comparing(Product::getPrice))
                .toList();
    }

    public List<Product> applyDiscount(double percent) {
        Consumer<Product> c =
                p -> p.setPrice(p.getPrice() - (p.getPrice() * percent / 100));

        List<Product> list = repo.findAll();
        list.forEach(c);
        return list;
    }
}
