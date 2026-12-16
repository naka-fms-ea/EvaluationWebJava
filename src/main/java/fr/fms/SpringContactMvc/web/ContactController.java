package fr.fms.SpringContactMvc.web;

import fr.fms.SpringContactMvc.business.ContactService;
import fr.fms.SpringContactMvc.entities.Contact;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }


    @GetMapping("index")
    public String index(Model model,
                        @RequestParam(name = "page", defaultValue = "0")int page,
                        @RequestParam(name = "keyword", defaultValue = "")String keyword) {

        Page<Contact> contacts = contactService.searchContacts(keyword, page, 5);

        model.addAttribute("listContact", contacts);
        model.addAttribute("keyword", keyword);

        return "contacts";

    }


}
