package fr.fms.SpringContactMvc.dao;

import fr.fms.SpringContactMvc.entities.Contact;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Long> {

    public Contact findById(long Id);

    @Query("select C from Contact C")
    public List<Contact> searchContacts();

    public void deleteById(long id);

    //Page<Contact> findByNameContains(String keyword, PageRequest of);

    //Page<Contact> findByNameContains(String name, PageRequest pageRequest);

}
