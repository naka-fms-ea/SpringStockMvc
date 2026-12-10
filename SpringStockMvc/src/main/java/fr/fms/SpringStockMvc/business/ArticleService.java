package fr.fms.SpringStockMvc.business;

import fr.fms.SpringStockMvc.entities.Article;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ArticleService {

    public List<Article> getAllArticles();

    public Page<Article> getArticlesByPage(int page, int size);

    public Page<Article> searchArticles(String keyword, int page, int size);

    public void deleteArticle(Long id);

    public void saveArticle(Article article);

    //public Article createArticle(double price, String description);

    //public void deleteArticle(Long id);

    //public Article updateArticle(Long id, double price, String description);

    //public Article getArticleById(Long id);*/

}
