package dev.felippevaz.controllers;

import dev.felippevaz.annotations.*;
import dev.felippevaz.http.HttpRequest;
import dev.felippevaz.http.HttpUtils;
import dev.felippevaz.models.Product;
import dev.felippevaz.services.ProductService;


@Controller("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @Get
    public void findProducts(HttpRequest request) {
        this.service.findAll().send(request);
    }

    @Post
    public void create(HttpRequest request) {
        this.service.createProduct(request.getObjectBody(Product.class)).send(request);
    }

    @Get("/{id}")
    public void read(HttpRequest request, String id) {
        this.service.readProduct(Long.parseLong(id)).send(request);
    }

    @Put("/{id}")
    public void update(HttpRequest request, String id) {
        this.service.updateProduct(Long.parseLong(id), request.getObjectBody(Product.class)).send(request);
    }

    @Delete("/{id}")
    public void delete(HttpRequest request, String id) {
        this.service.deleteProduct(Long.parseLong(id));
        HttpUtils.ok(request);
    }
}
