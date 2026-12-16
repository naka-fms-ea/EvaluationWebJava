package fr.fms.SpringContactMvc.web;

import fr.fms.SpringContactMvc.business.ContactService;
import fr.fms.SpringContactMvc.entities.Contact;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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

    @PostMapping("/delete")
    public String deleteContact(@RequestParam("id") Long id,
                                @RequestParam(name = "page", defaultValue = "0")int page,
                                @RequestParam(name = "keyword", defaultValue = "")String keyword,
                                RedirectAttributes redirectAttributes){

        contactService.deleteContact(id);

        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);

        return "redirect:/index";

    }

    @GetMapping("/contact")
    public String contact(Model model){

        model.addAttribute("contact", new Contact());

        return "contact";

    }

    @PostMapping("/save")
    public String saveContact(@ModelAttribute("contact") @Valid Contact contact, BindingResult bindingResult){

        if(bindingResult.hasErrors()){
            return "contact";
        }

        contactService.saveContact(contact);
        return "redirect:/index";
    }




}
