package com.alejandra.curso.springboot.webapp.springboot_web.controllers;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alejandra.curso.springboot.webapp.springboot_web.models.User;
import com.alejandra.curso.springboot.webapp.springboot_web.models.dto.UserDto;

// @Controller
@RestController
@RequestMapping("/api")
public class UserRestController {

    @GetMapping("/details")
    public UserDto destails() {

        User user = new User("Alejandra", "Buitrago"); 

        UserDto body = new UserDto();
        body.setUser(user);
        body.setTitle("Hola mundo Spring boot");

        return body;
    }


    @GetMapping("/list")
    public List<User> list() {

        User user = new User("Juan", "Lopez");
        User user2 = new User("Pedro", "Perez");
        User user3 = new User("Rodrigo", "Gomez");

        List<User> Users = Arrays.asList(user, user2, user3);

        // List<User> User = new ArrayList<>();
        // User.add(user);
        // User.add(user2);
        // User.add(user3);

        return Users;
    }


    @GetMapping("/details-map")
    // @RequestMapping(path="/details", method = RequestMethod.GET)
    public Map<String, Object> destailsMap() {

        User user = new User("Alejandra", "Buitrago"); 

        Map<String, Object> body = new HashMap<>();

        body.put("title", "Hola mundo Spring boot");
        // body.put("name", "Alejandra");
        // body.put("lastname", "Buitrago");
        body.put("user", user);
        return body;
    
    }

}
