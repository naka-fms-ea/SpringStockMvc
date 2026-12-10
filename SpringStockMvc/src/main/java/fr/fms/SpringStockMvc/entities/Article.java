package fr.fms.SpringStockMvc.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Entity
@Data @Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class Article implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull
    private double price;

    private String description;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 1, max = 100, message = "Le nom doit contenir entre 1 et 100 caractères")
    private String name;

    @NotBlank(message = "La marque est obligatoire")
    @Size(min = 1, max = 100, message = "La marque doit contenir entre 1 et 100 caractères")
    private String brand;

    @ManyToOne
    private Category category;

    public Article(double price, String description, String name, String brand) {
        this.price = price;
        this.description = description;
        this.name = name;
        this.brand = brand;
    }

    public Article(double price, String description, String name, String brand, Category category) {
        this.price = price;
        this.description = description;
        this.name = name;
        this.brand = brand;
        this.category = category;
    }

}
