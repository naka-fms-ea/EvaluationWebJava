package fr.fms.SpringContactMvc.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Entity
@Data @Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class Contact implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(min = 1, max = 100, message = "Le prénom doit contenir entre 1 et 100 caractères")
    private String firstName;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 1, max = 100, message = "Le nom doit contenir entre 1 et 100 caractères")
    private String lastName;

    @NotBlank(message = "L'email est obligatoire")
    @Size(min = 1, max = 100, message = "L'email doit contenir entre 1 et 100 caractères")
    private String email;

    @NotBlank(message = "Le téléphone est obligatoire")
    @Size(min = 1, max = 10, message = "Le téléphone doit contenir 10 caractères")
    private String phone;

    @NotBlank(message = "L'adresse est obligatoire")
    @Size(min = 1, max = 100, message = "L'adresse doit contenir entre 1 et 100 caractères")
    private String address;

   @ManyToOne
   @JoinColumn(name = "category_id")
    private Category category;

    public Contact(String firstName, String lastName, String email, String phone, String address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

}
