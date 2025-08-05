package uz.app.mixtj.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Video {
    @Id
    private Long id;
    @Size(min = 5)
    private String title;
    @Size(max = 200)
    private String content;
    private String url;
    @NotBlank(message = "Type is required")
    private String type;
    @ManyToOne
    private User user;
}
