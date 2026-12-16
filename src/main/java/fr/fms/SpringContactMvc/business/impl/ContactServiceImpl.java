package fr.fms.SpringContactMvc.business.impl;

import fr.fms.SpringContactMvc.business.ContactService;
import fr.fms.SpringContactMvc.dao.ContactRepository;
import fr.fms.SpringContactMvc.entities.Contact;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;

    public ContactServiceImpl(ContactRepository contactRepository) {
            this.contactRepository = contactRepository;
        }

    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    public Page<Contact> getContactsByPage(int page, int size) {
        return contactRepository.findAll(PageRequest.of(page, size, Sort.by("id")));
    }

    public Page<Contact> searchContacts(String keyword, int page, int size) {
        return contactRepository.findContactsByLastNameContains(keyword, PageRequest.of(page, size));
    }

    public void deleteContact(Long id) {
        contactRepository.deleteById(id);
    }

    public void saveContact(Contact contact) {
        contactRepository.save(contact);
    }


}
