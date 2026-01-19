package com.srvka.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.srvka.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
