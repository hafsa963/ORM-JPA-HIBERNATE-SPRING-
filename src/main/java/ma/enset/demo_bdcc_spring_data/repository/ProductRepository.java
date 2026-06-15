package ma.enset.demo_bdcc_spring_data.repository;

import ma.enset.demo_bdcc_spring_data.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product , Long> {


    List<Product> findByNameContains(String kw);
}
