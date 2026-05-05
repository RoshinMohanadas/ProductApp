package com.example.demo.api;

import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/demo")
public class ProductsControllerImpl
{
    private ProductService productService;

    @Autowired
    ProductsControllerImpl(ProductService productService)
    {
        this.productService = productService;
    }

    @GetMapping("/products")
    public List<ProductInfo> getProducts()
    {
        return productService.getProducts();
    }

    @PostMapping("/specific-products")
    public List<ProductInfo> getSpecificProducts(@RequestBody final List<Long> productIds)
    {
        return productService.getSpecificProducts(productIds);
    }

    @PostMapping("/products")
    public ProductInfo createProduct(@RequestBody final ProductInfo productInfo)
    {
        return productService.createProduct(productInfo);
    }

    @PutMapping("/products")
    public ProductInfo updateProduct(@RequestBody final ProductInfo updatedProduct)
    {
        return productService.updateProduct(updatedProduct);
    }
}
