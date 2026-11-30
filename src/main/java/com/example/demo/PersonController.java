package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/people";
    }

    @GetMapping("/people")
    public String people(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people";
    }

    @GetMapping("/people/{id}")
    public String person(@PathVariable("id") int id, Model model) {
        try {
            model.addAttribute("person", personService.getPerson(id));
            model.addAttribute("id", id);
        } catch (IndexOutOfBoundsException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found");
        }
        return "person";
    }

    @GetMapping("/people/new")
    public String newPersonForm(Model model) {
        model.addAttribute("person", new Person());
        return "person-form";
    }

    @PostMapping("/people/new")
    public String addPerson(@ModelAttribute("person") Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }
}