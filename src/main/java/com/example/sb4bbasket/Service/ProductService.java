package com.example.sb4bbasket.Service;

import com.example.sb4bbasket.Entity.Product;
import com.example.sb4bbasket.Entity.User;
import com.example.sb4bbasket.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;

    public Product insert(Product product) {
        return productRepository.save(product);
    }

    public List<Product> insertMany(List<Product> product) {
        return productRepository.saveAll(product);
    }

    public List<Product> fetch() {
        return productRepository.findAll();
    }

    public Product fetchbyid(Integer id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product update(Integer id, Product product) {
        Product product1=productRepository.findById(id).orElse(null);
        if(product1!=null)
        {
            product1.setProductcategory(product.getProductcategory());
            product1.setProductname(product.getProductname());
            product1.setProductprice(product.getProductprice());
            return productRepository.save(product1);
        }
        return null;
    }

    public String delete(Integer id) {
        if(productRepository.existsById(id))
        {
            productRepository.deleteById(id);
            return "Data deleted successfully";
        }
        return null;
    }
}
