package com.example.demo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PeopleService {

    private static final List<Person> people = new ArrayList<>();

    public List<Person> getPeople() {
        return people;
    }

    public Person getPerson(int id) {
        if (id < 0 || id >= people.size()) {
            return null;
        }
        return people.get(id);
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public void setPerson(int id, Person person) {
        if (id >= 0 && id < people.size()) {
            people.set(id, person);
        }
    }

    public void removePerson(int id) {
        if (id >= 0 && id < people.size()) {
            people.remove(id);
        }
    }
}
