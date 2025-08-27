package com.project.fproject.repository;

import com.project.fproject.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface prodRepo extends JpaRepository<Product,Integer>
{
    // Integer is the primary key value type
//    @Query("SELECT product.prodId from Product product")
//    List<Integer> findallIDs() ;
    @Query("SELECT p FROM Product p WHERE "
            + "LOWER (p.prodName) LIKE LOWER(CONCAT( '%' , :prodname ,'%' ) ) "
            + "OR  LOWER(p.brand) LIKE LOWER(CONCAT('%' , :prodname , '%') ) "
            + "OR  LOWER(p.category) LIKE LOWER(CONCAT('%' , :prodname , '%') ) "
    )
    List<Product> searchProductByProdName(String prodname);

}
