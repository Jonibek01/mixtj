package uz.app.mixtj.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Size;

@Entity
public class Comment {
    @Id
    private Long id;
    @Size(min = 20, max = 5000)
    private String text;
    @Size(min = 20, max = 1000)
    private String response;
    @ManyToOne
    private User user;
    @ManyToOne
    private News news;

}
