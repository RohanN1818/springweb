package com.springweb.springweb.controller;

import com.springweb.springweb.Product;
import com.springweb.springweb.service.productService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
public class ProductController {
    @Autowired
  private productService service;
    @GetMapping("/products")
    public List<Product> getProduct(){
        return service.getproduct();
    }
       @GetMapping("/products/{prod}")
    public Product getElementByid( @PathVariable int prod){
        return service.getElementByid(prod);
    }
  @PostMapping("/products")
    public void addProduct( @RequestBody Product prod ){
          service.addProduct(prod);
    }
    @PutMapping("/products")
    public void updateProduct(@RequestBody Product prod){
           service.updateproduct(prod);
    }
    @DeleteMapping("/delproduct/{prod}")
    public  void deleteProduct(@PathVariable int prod){
       service.deleteProduct(prod);
    }
}
