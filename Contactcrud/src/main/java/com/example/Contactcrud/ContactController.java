package com.example.Contactcrud;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    private final ContactRepository repo;

    public ContactController(ContactRepository repo) {
        this.repo = repo;
    }

    // GET all contacts
    @GetMapping
    public List<Contact> getAll() {
        return repo.findAll();
    }

    // POST add contact
    @PostMapping
    public String addContact(@RequestBody Contact contact) {
        repo.save(contact);
        return "Contact added successfully";
    }

    // DELETE contact by id
    @DeleteMapping("/{id}")
    public String deleteContact(@PathVariable int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Contact deleted!";
        }
        return "Contact not found!";
    }

    // PUT update contact
    @PutMapping("/{id}")
    public String updateContact(@PathVariable int id,
                                @RequestBody Contact updatedContact) {

        return repo.findById(id)
                .map(contact -> {
                    contact.setName(updatedContact.getName());
                    contact.setEmail(updatedContact.getEmail());
                    contact.setPhoneNumber(updatedContact.getPhoneNumber());
                    repo.save(contact);
                    return "Contact updated successfully";
                })
                .orElse("Contact not updated");
    }
}
