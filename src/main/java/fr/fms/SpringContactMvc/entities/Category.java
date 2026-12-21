package fr.fms.SpringContactMvc.entities;

import fr.fms.SpringContactMvc.entities.Contact;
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

    /**
     * Constructor of the Category class
     *
     * @param name
     */
    public Category(String name) {
        this.name = name;
    }

}
