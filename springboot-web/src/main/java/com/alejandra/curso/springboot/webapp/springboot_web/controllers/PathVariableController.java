package com.alejandra.curso.springboot.webapp.springboot_web.controllers;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alejandra.curso.springboot.webapp.springboot_web.models.User;
import com.alejandra.curso.springboot.webapp.springboot_web.models.dto.ParamDto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/var")
public class PathVariableController {

    @Value("${username.config}")
    private String username;

    // @Value("${message.config}")
    // private String message;

    @Value("${arrayList.config}") // value para inyectar configuraciones 
    private List<String> arrayList;

    @Value("${code.config}")
    private Integer code;

    // @Value("${arrayList.config}")
    // private String[] arrayList;

    @Value("#{'${arrayList.config}'.toUpperCase().split(',')}") // SpEL -> activa Spring Expresion Language, que permite hacer lógica dentro de la anotación 
    private List<String> valuesList;

    @Value("#{'${arrayList.config}'.toUpperCase()}")
    private String valueString;
    
    @Value("#{${valueMap.config}}")
    private Map <String, Object> valueMap;

    @Value("#{${valueMap.config}.product}")
    private String product;

    @Value("#{${valueMap.config}.price}")
    private String price;

    @Autowired // busca algún componente de spring que esté almacenado en su contenedor
    private Environment enviroment; // Environment, bean propio de spring 

    @GetMapping("baz/{message}")
    public ParamDto baz(@PathVariable String message) {

        ParamDto param = new ParamDto();
        param.setMessage(message);

        return param;
    }

    @GetMapping("mix/{product}/{id}")
    public Map<String, Object> mix(@PathVariable String product, @PathVariable Integer id) {

        Map<String, Object> json = new HashMap<>();
        json.put("product", product);
        json.put("id", id);

        return json;
    }

    @PostMapping("/create")
    public User createUser(@RequestBody User user) {
        // User user = new User();

        user.setName(user.getName().toUpperCase());
        user.setEmail(user.getEmail().toUpperCase());
        return user;
    }

    @GetMapping("/values")
    public Map<String, Object> values(@Value("${message.config}") String message) {

        Map<String, Object> json = new HashMap<>();

        json.put("username", username);
        json.put("message", message);
        json.put("message2", enviroment.getProperty("message.config"));
        json.put("code", code);
        json.put("code1", enviroment.getProperty("code.config", Long.class)); // cast 1 
        json.put("code2", Integer.valueOf(enviroment.getProperty("code.config"))); // cast 2 
        json.put("arrayList", arrayList);
        json.put("valuesList", valuesList);
        json.put("valueString", valueString);
        json.put("valueMap", valueMap);
        json.put("product", product);
        json.put("price", price);
        return json;
    }
}
