package com.srvka.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.srvka.HttpMessages;
import com.srvka.dto.ResponseWrapper;
import com.srvka.entity.Product;
import com.srvka.exception.ProductNotExistException;
import com.srvka.repo.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepository productRepository;

	@Override
	public ResponseWrapper<List<Product>> getAllProducts() {
		List<Product> products = productRepository.findAll();
		return new ResponseWrapper<List<Product>>(HttpStatus.OK, HttpMessages.PRODUCT_FETCH_SUCCESS, products);
	}

	@Override
	public ResponseWrapper<Product> getProductById(Long id) {
		Optional<Product> product = productRepository.findById(id);
		return new ResponseWrapper<Product>(HttpStatus.OK, HttpMessages.PRODUCT_FETCH_SUCCESS, product.get());
	}

	@Override
	public ResponseWrapper<Product> createProduct(Product product) {
		Product savedProduct = productRepository.save(product);
		return new ResponseWrapper<Product>(HttpStatus.OK, HttpMessages.PRODUCT_SAVED_SUCCESS, savedProduct);
	}

	@Override
	public ResponseWrapper<Product> updateProduct(Long id, Product product) throws Exception {
		Optional<Product> isExist = productRepository.findById(id);
		if (isExist.isEmpty()) {
			throw new ProductNotExistException(HttpMessages.PRODUCT_NOT_EXIST);
		}
		Product existingProduct = isExist.get();
		existingProduct.setName(product.getName());
		existingProduct.setDescription(product.getDescription());
		existingProduct.setPrice(product.getPrice());
		return new ResponseWrapper<Product>(HttpStatus.OK, HttpMessages.PRODUCT_UPDATED_SUCCESS,
				productRepository.save(existingProduct));
	}

	@Override
	public ResponseWrapper<String> deleteProduct(Long id) {
		Optional<Product> product = productRepository.findById(id);
		if (product.isPresent()) {
			productRepository.delete(product.get());
			return new ResponseWrapper<String>(HttpStatus.OK, HttpMessages.PRODUCT_DELETED_SUCCESS, null);
		} else {
			return new ResponseWrapper<String>(HttpStatus.NOT_FOUND, HttpMessages.PRODUCT_NOT_EXIST, null);
		}
	}

}
