package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/people")
@CrossOrigin(origins = "http://localhost:4200")
public class PeopleRestController {

    @Autowired
    private PeopleService peopleService;

    @GetMapping
    public List<Person> getAllPeople() {
        return peopleService.getPeople();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Person> getPerson(@PathVariable int id) {
        Person p = peopleService.getPerson(id);
        if (p == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(p);
    }

    @PostMapping
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        peopleService.addPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(person);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Person> updatePerson(@PathVariable int id, @RequestBody Person person) {
        if (peopleService.getPerson(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        peopleService.setPerson(id, person);
        return ResponseEntity.ok(person);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerson(@PathVariable int id) {
        if (peopleService.getPerson(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        peopleService.removePerson(id);
        return ResponseEntity.noContent().build();
    }
}
