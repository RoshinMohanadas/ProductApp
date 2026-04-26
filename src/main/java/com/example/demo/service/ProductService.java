package com.example.demo.service;

import com.example.demo.api.ProductInfo;
import com.example.demo.entity.Product;
import com.example.demo.persistence.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ProductService
{
    ProductRepository productRepository;

    @Autowired
    ProductService(ProductRepository productRepository)
    {
        this.productRepository = productRepository;
    }

    @Transactional
    public ProductInfo createProduct(final ProductInfo productInfo)
    {
        System.out.println("Input product: " + productInfo);

        Product product = Product.builder()
                .name(productInfo.getName())
                .description(productInfo.getDescription())
                .build();
        productRepository.saveAndFlush(product);
        productInfo.setId(product.getId());
        return productInfo;
    }

    @Transactional
    public List<ProductInfo> getProducts()
    {
        List<Product> products = productRepository.findAll();

        if(!CollectionUtils.isEmpty(products))
        {
            return products.stream().map(p -> ProductInfo.builder()
                    .id(p.getId())
                    .name(p.getName())
                    .description(p.getDescription())
                    .build()).toList();
        }
        else
        {
            return new ArrayList<ProductInfo>();
        }
    }
}
