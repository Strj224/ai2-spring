package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PeopleController {

    @Autowired
    private PeopleService peopleService;

    @GetMapping("/people")
    public String listPeople(Model model) {
        model.addAttribute("people", peopleService.getPeople());
        return "people";
    }

    @GetMapping("/people/{id}")
    public String getPerson(@PathVariable int id, Model model) {
        model.addAttribute("person", peopleService.getPerson(id));
        model.addAttribute("id", id);
        return "person";
    }

    // Formularz dodawania
    @GetMapping("/people/add")
    public String addPersonForm(Model model) {
        model.addAttribute("person", new Person());
        return "add-person";
    }

    @PostMapping("/people/add")
    public String addPersonSubmit(@ModelAttribute Person person) {
        peopleService.addPerson(person);
        return "redirect:/people";
    }
}
