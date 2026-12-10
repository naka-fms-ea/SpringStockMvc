package fr.fms.SpringStockMvc.entities;

import fr.fms.SpringStockMvc.entities.Article;
import jakarta.persistence.*;
import lombok.*;

import java.util.Collection;

@Entity
@Data @Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String description;

    @OneToMany(mappedBy = "category")
    private Collection<Article> articles;

    public Category(String name, String description) {
        this.name = name;
        this. description = description;
    }


}
