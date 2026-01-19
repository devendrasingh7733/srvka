package com.srvka.service;

import java.util.List;

import com.srvka.dto.ResponseWrapper;
import com.srvka.entity.Product;

public interface ProductService {
	
	ResponseWrapper<List<Product>> getAllProducts();
    
	ResponseWrapper<Product> getProductById(Long id);
    
    ResponseWrapper<Product> createProduct(Product product);
    
    ResponseWrapper<Product> updateProduct(Long id, Product product) throws Exception;
    
    ResponseWrapper<String> deleteProduct(Long id);
}
