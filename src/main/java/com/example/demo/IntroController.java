package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class IntroController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello!";
    }

    @GetMapping("/search")
    public String search(@RequestParam(name = "name", defaultValue = "def") String name) {
        return "Söker efter namn: " + name;
    }


    @GetMapping("/dogs/{id}")
    public String getDogById(@PathVariable("id") String id) {

        return "Hunden med ID: " + id;
    }

    @PostMapping("/person")
    public String createPerson(@RequestBody Person person) {

        return "Skapar " + person.getName() + " som är " + person.getAge() + " år" ;
    }
}


// GET /dogs/{id}

// GET /search?name=david

// POST /dogs
//{
//    name: david
//
// }

// skapa två endpoints
// /encrypt   - skickas ett ord med "david" ->  "eavie"
// /decrypt   - skickas "eavie" -> "david"
