package com.springweb.springweb.Reposatory;

import com.springweb.springweb.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {

}
