package com.example.demo.util;

import com.example.demo.api.ProductInfo;
import com.example.demo.entity.Product;

public class Mapper
{
    private Mapper()
    {

    }

    public static ProductInfo convertProduct(Product product)
    {
        return ProductInfo.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .build();
    }

    public static void copyDtoToEntity(ProductInfo source, Product destination)
    {
        destination.setName(source.getName());
        destination.setDescription(source.getDescription());
        destination.setPrice(source.getPrice());
    }
}
