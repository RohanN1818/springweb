package com.springweb.springweb.service;

import com.springweb.springweb.Product;
import com.springweb.springweb.Reposatory.ProductRepository;
import org.hibernate.sql.model.PreparableMutationOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class productService {
     @Autowired
    ProductRepository repo;

//        List<Product> products = new ArrayList<>(List.of(new Product("Iphone", 20, 23000),
//                new Product("celingfan", 21, 45000),
//                new Product("viberator", 22, 2000)));

    public List<Product> getproduct(){
        return repo.findAll();
    }

    public Product getElementByid(int Prod){
//        for(Product p : products){
//            if (p.getId() == Prod){
                return repo.findById(Prod).orElse(null);
            }



    public void addProduct(Product prod){
      repo.save(prod);
    }
    public void updateproduct(Product prod){
    repo.save(prod);
//        int index = 0;
//        for(int i = 0; i<products.size(); i ++){
//            if(products.get(i).getId() == prod.getId() ){
//                index = i;
//                 products.set(index,prod);
//            }
//        }
    }
    public void deleteProduct(int prod){
     repo.deleteById(prod);
//       int  index = 0;
//       for(int i = 0; i<products.size(); i++){
//           if(products.get(i).getId() == prod){
//               index = i;
//           }
//        }
//        products.remove(index);
//    }

}
}
