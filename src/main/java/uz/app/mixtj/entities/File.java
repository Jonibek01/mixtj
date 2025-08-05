package uz.app.mixtj.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class File {
    @Id
    private Long id;
    private String size;
    private String formats;
    @ManyToOne
    private User user;


}
