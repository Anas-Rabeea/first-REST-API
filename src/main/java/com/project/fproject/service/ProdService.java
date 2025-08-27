package com.project.fproject.service;

import com.project.fproject.model.Product;
import com.project.fproject.repository.prodRepo;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

import java.util.List;

@Service
public class ProdService
{
//    @Autowired
    private final prodRepo prodrepo;
    private final  WebClient webClient ;
    public ProdService(prodRepo prodrepo , WebClient.Builder webClientBuilder)
    {

        this.prodrepo  = prodrepo ;
        ExchangeStrategies es = ExchangeStrategies.builder().codecs(configurer -> configurer.defaultCodecs()
                .maxInMemorySize(10 * 1024 * 1024)).build() ; // 10 MB


        this.webClient = webClientBuilder.exchangeStrategies(es)
        .build() ;

    }


    public List<Product> getProducts()
    {
        return prodrepo.findAll();
    }

    public void addProduct(Product product)
    {
        prodrepo.save(product);
    }
    public Product getProductById(int id )
    {
        return prodrepo.findById(id).orElse(null);
    }


    public Product addProduct2(Product product , MultipartFile image)
    {
        try {
            product.setImageName(image.getOriginalFilename());
            product.setImageType(image.getContentType());
            product.setImageData(image.getBytes());
            return prodrepo.save(product) ;
        }
        catch (IOException e )
        {
            return null ;
        }

    } // end addProduct2

    public byte[] getImage(int id)
    {
        Product p = getProductById(id);
        // I want to fetch the byte[] of image variable
         return p.getImageData() ;
    }

    // add from chatgpt
    public Product addProductFinal(Product product)
    {
        if (product.getProdId() == 0 ) {
            return null;
        }
        else {
            String imageurl = product.getImageUrl();
            byte[] imagebytes = webClient.get().
                    uri(imageurl)
                    .retrieve()
                    .bodyToMono(byte[].class)
                    .block();
            // also this is very vulnerable
            String imagename = imageurl.substring(imageurl.lastIndexOf("/") + 1); // get the index of / and add 1 then the rest will be the image name
            product.setImageName(imagename);
            // the below code is very vulnerable
            String content_type = imageurl.substring(imageurl.lastIndexOf(".") + 1);
            product.setImageType(content_type);
            product.setImageData(imagebytes);
            return prodrepo.save(product);
        }
    } // end addProductFinal

    public Product updateProduct(Product product) {
//       int[] prodids = prodrepo.findAll().
        boolean exists = prodrepo.existsById(product.getProdId());
        if (exists)
            return prodrepo.save(product)  ;
        else
            return  null ;
    }

    public boolean deleteProduct(Product product)
    {
        boolean exists = prodrepo.existsById(product.getProdId());
        if (exists)
        {
            prodrepo.delete(product);
            return true;
        }
        else
            return  false ;
    }


    public List<Product> searchByName(String name)
    {
        return prodrepo.searchProductByProdName(name);

    }
}
