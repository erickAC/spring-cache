package br.com.cache.cache.resources;

import java.time.LocalDateTime;
import java.util.List;

import br.com.cache.cache.domains.Product;
import br.com.cache.cache.domains.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductResource {

  @Autowired
  private ProductRepository productRepository;

  @GetMapping
  @Cacheable(value = "products")
  public ResponseEntity<List<Product>> findAll() {
    List<Product> products = productRepository.findAll();
    products.forEach(product -> product.setHour(LocalDateTime.now()));
    return ResponseEntity.ok(products);
  }

}
