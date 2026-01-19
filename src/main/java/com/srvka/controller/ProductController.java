package com.srvka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.srvka.dto.ResponseWrapper;
import com.srvka.entity.Product;
import com.srvka.service.ProductService;

import jakarta.validation.Valid;

@RequestMapping("products")
@RestController
public class ProductController {

	@Autowired
	private ProductService productService;

	@GetMapping
	public ResponseEntity<ResponseWrapper<List<Product>>> getAllProducts() {
		ResponseWrapper<List<Product>> resp = productService.getAllProducts();
		return ResponseEntity.ok(resp);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ResponseWrapper<Product>> getProduct(@PathVariable Long id) {
		ResponseWrapper<Product> resp = productService.getProductById(id);
		return ResponseEntity.ok(resp);
	}

	@PostMapping
	public ResponseEntity<ResponseWrapper<Product>> createProduct(@Valid @RequestBody Product product) {
		ResponseWrapper<Product> resp = productService.createProduct(product);
		return ResponseEntity.ok(resp);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ResponseWrapper<Product>> updateProduct(@PathVariable Long id, @Valid @RequestBody Product product) throws Exception {
		ResponseWrapper<Product> rWProduct = productService.updateProduct(id, product);
		return ResponseEntity.ok(rWProduct);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseWrapper<String>> deleteProduct(@PathVariable Long id) {
		ResponseWrapper<String> dProduct  = productService.deleteProduct(id);
		return ResponseEntity.ok(dProduct);
	}

}
