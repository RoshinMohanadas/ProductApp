package com.example.demo.service;

import com.example.demo.api.ProductInfo;
import com.example.demo.entity.Product;
import com.example.demo.persistence.ProductRepository;
import com.example.demo.util.Mapper;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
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
                .price(productInfo.getPrice())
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
            return products.stream().map(Mapper::convertProduct).toList();
        }
        else
        {
            return new ArrayList<ProductInfo>();
        }
    }

    public List<ProductInfo> getSpecificProducts(final List<Long> productIds)
    {
        List<Product> products = productRepository.findAllById(productIds);

        if(!CollectionUtils.isEmpty(products))
        {
            return products.stream().map(Mapper::convertProduct).toList();
        }
        else
        {
            return new ArrayList<ProductInfo>();
        }
    }
}
