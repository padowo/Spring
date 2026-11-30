package com.example.demo;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;



import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
//@SessionScope
public class PersonService {

    private List<Person> people;

    @PostConstruct
    public void init() {
        people = new ArrayList<>();
        people.add(new Person("Jan", "Kowalski"));
        people.add(new Person("Anna", "Nowak"));
    }

    public List<Person> getPeople() {
        return people;
    }

    public Person getPerson(int id) {
        return people.get(id);
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public void setPerson(int id, Person person) {
        people.set(id, person);
    }

    public void removePerson(int id) {
        people.remove(id);
    }
}