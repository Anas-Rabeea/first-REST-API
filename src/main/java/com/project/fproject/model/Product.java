package com.project.fproject.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.awt.*;
import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product
{
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int prodId ;
    private String prodName ;
    private BigDecimal prodPrice ;
    private int prodQuantity ;
    private boolean available ;
    private String category ;
    @JsonFormat(shape = JsonFormat.Shape.STRING , pattern = "DD-MM-YYYY")
    private Date releaseDate ;
    private String brand ;
    private String imageName ;
    private String imageType ;
    private String imageUrl ;
    @Lob
    private byte[] imageData;
//    private final Image image ;


}
