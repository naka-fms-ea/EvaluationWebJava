package fr.fms.SpringContactMvc.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ContactController {

    @GetMapping("/index")
    public String index() {
        return "contacts";
    }

}
