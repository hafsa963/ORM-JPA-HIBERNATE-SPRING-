package ma.enset.demo_bdcc_spring_data;

import ma.enset.demo_bdcc_spring_data.entities.Product;
import ma.enset.demo_bdcc_spring_data.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.Locale;

@SpringBootApplication
public class DemoBdccSpringDataApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoBdccSpringDataApplication.class, args);
	}


	@Bean
	CommandLineRunner cmdstart(ProductRepository productRepository){
		return args -> {

			Product p1 = new Product();
			p1.setName("mac 8 ");
			p1.setPrice(15000);
			p1.setQuantity(4);
			Product p2 = new Product(null,"Mac os 12",12222,4);
			Product p3 = Product.builder()
					.name("lenovo")
					.price(6000)
					.quantity(12)
					.build();
			productRepository.save(p1);
			productRepository.save(p2);
			productRepository.save(p3);

			List<Product> products = productRepository.findAll();
			products.forEach(p -> {
				System.out.println(p.toString());
			});

		};
	}
}
