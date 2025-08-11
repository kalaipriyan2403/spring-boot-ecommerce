package com.kalai.mywebApplication.Controller;

import com.kalai.mywebApplication.Model.Product;
import com.kalai.mywebApplication.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
public class ProductController {
    @Autowired
    private ProductService service;


    @GetMapping("/Products")
    public ResponseEntity<List<Product>> products(){
        return new ResponseEntity<>(service.getproducts(),HttpStatus.OK);
    }


    @GetMapping("/Product/{id}")
    public ResponseEntity<Product> getproductbyId(@PathVariable int id){
        Product prod=service.getproductbyId(id);
        if(prod!=null){
            return new ResponseEntity<>(prod,HttpStatus.FOUND);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    @PostMapping("/Product")
    public ResponseEntity<Product> addproduct(@RequestBody Product prod){
        return new ResponseEntity<>(service.addproduct(prod),HttpStatus.OK);
    }

    @PutMapping("/Product/{id}")
    public ResponseEntity<Product> updateproduct(@RequestBody Product prod){
        return  new ResponseEntity<>(service.updateproduct(prod),HttpStatus.OK);
    }


    @DeleteMapping("/Products")
    public void DeleteAllProducts(){
        service.Deleteallproducts();
    }


    @DeleteMapping("/Product/{id}")
    public void deleteproductById(@PathVariable int id){
        service.Deleteproductbyid(id);
    }
}
