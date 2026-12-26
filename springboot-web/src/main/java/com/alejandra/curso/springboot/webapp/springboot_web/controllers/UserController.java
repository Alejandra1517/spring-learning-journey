package com.alejandra.curso.springboot.webapp.springboot_web.controllers;

// import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.alejandra.curso.springboot.webapp.springboot_web.models.User;

@Controller
public class UserController {

    @GetMapping("/details")
    public String destails(Model model) {

        User user = new User("Alejandra", "Buitrago");

        // user.setEmail("alejandrabuitrago1517@gmail.com");

        model.addAttribute("title", "Hola mundo Spring boot");
        model.addAttribute("user", user);
        // model.addAttribute("lastname", "Buitrago");
        return "details";

    }

    @GetMapping("/list")
    public String list(ModelMap model) {

        // List<User> users = new ArrayList<>();
        // List<User> users = Arrays.asList(new User("Juana", "Perez",
        // "juana@gmail.com"),
        // new User("Carolina", "Giraldo", "carol@gmail.com"),
        // new User("Benito", "Juarez"));

        // model.addAttribute("users", users);
        model.addAttribute("title", "Listado de usuarios");
        return "list";
    }

    // Agrega datos comunes al modelo (disponible para la vista)
    @ModelAttribute("users")
    public List<User> UsersModel() {
        return Arrays.asList(new User("Juana", "Perez", "juana@gmail.com"),
                new User("Carolina", "Giraldo", "carol@gmail.com"),
                new User("Benito", "Juarez"));
    }
}
