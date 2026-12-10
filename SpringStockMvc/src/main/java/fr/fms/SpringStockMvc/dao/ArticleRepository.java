package fr.fms.SpringStockMvc.dao;

import fr.fms.SpringStockMvc.entities.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    public Article findById(long Id);

    @Query("select A from Article A where A.id = :x")
    public List<Article> searchArticleById(@Param("x") Integer kw);

    @Query("select A from Article A")
    public List<Article> searchArticles();

    public void deleteById(long id);

    Page<Article> findByNameContains(String name, PageRequest pageRequest);

}
