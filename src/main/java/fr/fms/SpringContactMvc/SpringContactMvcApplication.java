package fr.fms.SpringContactMvc;

import fr.fms.SpringContactMvc.dao.ContactRepository;
import fr.fms.SpringContactMvc.entities.Contact;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringContactMvcApplication implements CommandLineRunner {

	ContactRepository contactRepository;

	public SpringContactMvcApplication(ContactRepository contactRepository) {
		this.contactRepository = contactRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringContactMvcApplication.class, args);
	}

	@Override
	public void run(String... args) {

		contactRepository.save(new Contact("Prénom1", "Nom1", "email1", "phone1", "address1"));
		contactRepository.save(new Contact("Prénom2", "Nom2", "email2", "phone2", "address2"));
		contactRepository.save(new Contact("Prénom3", "Nom3", "email3", "phone3", "address3"));
		contactRepository.save(new Contact("Prénom4", "Nom4", "email4", "phone4", "address4"));
		contactRepository.save(new Contact("Prénom5", "Nom5", "email5", "phone5", "address5"));
		contactRepository.save(new Contact("Prénom6", "Nom6", "email6", "phone6", "address6"));
		contactRepository.save(new Contact("Prénom7", "Nom7", "email7", "phone7", "address7"));
		contactRepository.save(new Contact("Prénom8", "Nom8", "email8", "phone8", "address8"));
		contactRepository.save(new Contact("Prénom9", "Nom9", "email9", "phone9", "address9"));
		contactRepository.save(new Contact("Prénom10", "Nom10", "email10", "phone10", "address10"));

		contactRepository.findAll().forEach(System.out::println);

	}


}
