package dev.felippevaz.services;

import dev.felippevaz.http.HttpResponse;
import dev.felippevaz.models.Product;
import dev.felippevaz.repository.ProductRepository;

public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public HttpResponse findAll() {
        return new HttpResponse().setStatus(200)
                                 .addObject("products", this.repository.findAll());
    }

    public HttpResponse createProduct(Product product) {
        return new HttpResponse().setStatus(201).addObject("product", this.repository.save(product));
    }

    public HttpResponse readProduct(Long id) {
        return new HttpResponse().setStatus(200).addObject("product", this.getProduct(id));
    }

    public HttpResponse updateProduct(Long id, Product updatedProduct) {
        return new HttpResponse().setStatus(200).addObject("product",this.repository.update(id, updatedProduct, "id"));
    }

    public void deleteProduct(Long id) {
        this.repository.deleteById(id);
    }

    private Product getProduct(Long id) {
        return repository.findById(id);
    }
}
