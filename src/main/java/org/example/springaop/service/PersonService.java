package org.example.springaop.service;

import org.example.springaop.model.Person;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class PersonService {

  ArrayList<Person> people =
      new ArrayList<>(
          Arrays.asList(new Person("Alice", 30), new Person("Bob", 25), new Person("Charlie", 35)));

  public Person getPersonByName(String name) {
    System.out.println("getPersonByName called");
    for (Person person : people) {
      if (person.getName().equalsIgnoreCase(name)) {
        return person;
      }
    }
    return null;
  }

  public List<Person> getAllPeople() {
    System.out.println("getAllPeople called");
    return people;
  }

  public Person createPerson(String name, int age) {
    System.out.println("createPerson called");
    Person created = new Person(name, age);
    people.add(created);
    return created;
  }
}
