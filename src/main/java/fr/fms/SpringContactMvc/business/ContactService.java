package fr.fms.SpringContactMvc.business;

import fr.fms.SpringContactMvc.entities.Contact;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ContactService {

    public List<Contact> getAllContacts();

    public Page<Contact> getContactsByPage(int page, int size);

    //public Page<Contact> searchContacts(String keyword, int page, int size);

    public void deleteContact(Long id);

    public void saveContact(Contact contact);

}
