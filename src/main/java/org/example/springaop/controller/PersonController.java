package org.example.springaop.controller;

import org.example.springaop.model.Person;
import org.example.springaop.service.PersonService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/persons")
@Validated
public class PersonController {

  private final PersonService personService;

  public PersonController(PersonService personService) {
    this.personService = personService;
  }

  @PostMapping
  public ResponseEntity<Person> createPerson(@RequestBody Person person) {
    System.out.println("createPerson endpoint called");
    Person saved = personService.createPerson(person.getName(), person.getAge());
    return ResponseEntity.ok(saved);
  }

  @GetMapping("/{name}")
  public ResponseEntity<Person> getPersonByName(@PathVariable String name) {
    System.out.println("getPersonByName endpoint called");
    Person person = personService.getPersonByName(name);
    if (person != null) {
      return ResponseEntity.ok(person);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @GetMapping
  public ResponseEntity<List<Person>> getAllPeople() {
    System.out.println("getAllPeople endpoint called");
    return ResponseEntity.ok(personService.getAllPeople());
  }
}
