package com.kalai.mywebApplication.Service;

import com.kalai.mywebApplication.Model.Product;
import com.kalai.mywebApplication.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepo repo;
    @Autowired
    private Product product;

    public List<Product> getproducts() {
        return repo.findAll();
    }

    public Product getproductbyId(int id) {
        return repo.findById(id).orElse(null);
    }


    public Product addproduct(Product prod) {
        return repo.save(prod);
    }

    public Product updateproduct(Product prod) {
        Optional<Product> prods = repo.findById(product.getProdId());
        if (prods.isPresent()) {
            Product existing=prods.get();
            existing.setProdName(prod.getProdName());
            existing.setPordcost(prod.getPordcost());
            existing.setProddesc(prod.getProddesc());
            existing.setProdBrand(prod.getProdBrand());
            existing.setProdAvailable(prod.getProdAvailable());
            existing.setProdReleaseDate(prod.getProdReleaseDate());
            existing.setProdQuantity(prod.getProdQuantity());
            existing.setProdCategory(prod.getProdCategory());
            return repo.save(existing);
        } else {
            return repo.save(prod);
        }
    }


    public void Deleteallproducts() {
        repo.deleteAll();
    }

    public void Deleteproductbyid(int id) {
         repo.deleteById(id);
    }
}
