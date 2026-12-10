package fr.fms.SpringStockMvc;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.dao.ArticleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringStockMvcApplication implements CommandLineRunner {

	ArticleRepository articleRepository;

	public SpringStockMvcApplication(ArticleRepository articleRepository) {
		this.articleRepository = articleRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringStockMvcApplication.class, args);
	}

	@Override
	public void run(String... args) {
		articleRepository.save(new Article(300, "Samsung S50", "S50", "Samsung"));
		articleRepository.save(new Article(400, "iPhone 51", "iPhone 51", "Apple"));
		articleRepository.save(new Article(200, "Huawei P33", "P33", "Huawei"));
		articleRepository.save(new Article(500, "Xiaomi MachinTruc63", "MachinTruc63", "Xiaomi"));

		articleRepository.save(new Article(400, "Pixel 52", "Pixel 52", "Google"));
		articleRepository.save(new Article(200, "Téléphone1", "Téléphone1", "Marque1"));
		articleRepository.save(new Article(500, "Téléphone1_FINAL_FINAL", "Téléphone1_FINAL_FINAL", "Marque1_FINAL"));
		articleRepository.save(new Article(300, "MT2235", "MT2235", "Motorola"));
		articleRepository.save(new Article(400, "3310", "3310", "Nokia"));


		articleRepository.findAll().forEach(System.out::println);

	}

}
