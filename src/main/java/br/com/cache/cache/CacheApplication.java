package br.com.cache.cache;

import br.com.cache.cache.domains.Product;
import br.com.cache.cache.domains.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableCaching
public class CacheApplication {

  @Autowired
  private ProductRepository productRepository;

  public static void main(String[] args) {
    SpringApplication.run(CacheApplication.class, args);
  }

  @Bean
  public ApplicationRunner insertProduct() {
    return (args) -> {
      Product product = new Product("Arroz", 10_30D);
      productRepository.save(product);
    };
  }

}
