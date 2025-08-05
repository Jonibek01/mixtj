package uz.app.mixtj.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class News {
    @Id
    private Long id;
    @Size(min = 10)
    private String title;
    private String content;
    @NotBlank(message = "Category is required")
    private String category;
    @Size(max = 5)
    @Max(5)
    private String tags;
    @ManyToOne
    private User author;
}
