package com.project.fproject.controller;

import com.project.fproject.model.Product;
import com.project.fproject.service.ProdService;

import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController
{
    @Autowired
    private ProdService prodservice;

    @GetMapping("/greeting")
    public String greeting(){ return "Hello there!" ; }

    // Get All the products
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts()
    {
        return new ResponseEntity<>(prodservice.getProducts() , HttpStatus.OK);
    }


    @GetMapping("/getproduct/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id )
    {
        Product prod = prodservice.getProductById(id);
            if (prod != null)
                return new ResponseEntity<>(prod , HttpStatus.OK);
            else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND) ;
    }
    @PostMapping("/addproduct")
    public void addProduct(@RequestBody  Product product)
    {
        prodservice.addProduct(product) ;
    }


    @PostMapping("/addproduct2")
    public ResponseEntity<?> addProduct2(@RequestPart  Product product,
                                         @RequestPart MultipartFile image)
    {
            try{

                Product prod2 =  prodservice.addProduct2(product , image);
                return new ResponseEntity<>(prod2 , HttpStatus.CREATED) ;
            }
            catch (Exception e)
            {
                return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR) ;
            }
    } // end addProduct2 Controller

    // Controller for the image fetching from the DB
    @GetMapping("/products/{id}/image")
    public ResponseEntity<byte[]> getImage(@PathVariable int id)
    {
        try {
            Product prod = prodservice.getProductById(id) ;
            byte[] img = prod.getImageData() ;
            // my solution is the line below only
//            return new ResponseEntity<>(prodservice.getImage(id) , HttpStatus.OK);
            return ResponseEntity.ok()
                    .contentType(MediaType.valueOf(prod.getImageType()))
                    .body(img) ;
        }
        catch (Exception e)
        { return new ResponseEntity<>(HttpStatus.NOT_FOUND) ; }
    } // end getImage

    @PostMapping("/add")
    public ResponseEntity<?> addProductFinal(@RequestBody Product prod)
    {
        Product prod2 = prodservice.addProductFinal(prod) ;
        if (prod2 != null)
            return new ResponseEntity<>(HttpStatus.CREATED ) ;
        else
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @PutMapping("/updateproduct")
    public ResponseEntity<String> updateProduct(@RequestBody Product product)
    {
        Product product1 = prodservice.updateProduct(product) ;
        if (product1 != null)
                return new ResponseEntity<>("Object Updated" , HttpStatus.OK) ;
        else
            return new ResponseEntity<>("Object Not Found" , HttpStatus.NOT_FOUND) ;
    }


    @DeleteMapping("/deleteproduct")
    public ResponseEntity<String> deleteProduct(@RequestBody Product product)
    {
        boolean p = prodservice.deleteProduct(product) ;
        if (p)
            return new ResponseEntity<>("Product Deleted" , HttpStatus.OK) ;
        else
            return new ResponseEntity<>("Product Not Found" , HttpStatus.NOT_FOUND) ;
    }

    @GetMapping("/search")
    // this will be like this /api/search?name=BWM
    public ResponseEntity<List<Product>> searchByName(@RequestParam String name )
    {
    List<Product> products = prodservice.searchByName(name) ;
    // for debugging
         System.out.println("Searching for : " + name);
    return new  ResponseEntity<>(products , HttpStatus.OK) ;
    }




}
