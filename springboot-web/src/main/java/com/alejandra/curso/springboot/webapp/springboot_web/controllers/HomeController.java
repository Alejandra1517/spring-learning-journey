package com.alejandra.curso.springboot.webapp.springboot_web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Redirect genera una nueva petición a una ruta existente dentro del proyecto, refresca el navegador y todos los parametros que teniamos antes del redirect, se pierden.

    // request.getRequestDispatcher("/details").forward(request, response) con forward se mantiene dentro de la misma petición, despacha a otra acción del controlador pero sin recargar la página.

    @GetMapping({"", "/", "/home"})
    public String Home() {
        // devolver listas  con comillas dobles
        // return "redirect:/list";  // Le dice al navegador que haga otra petición nueva
        return "forward:/list";  // Va a otra vista dentro del servidor

    }

}


// java -jar .springboot-web-0.0.1-SNAPSHOT.jar -> correr aplicación
// mvnw clean package  -> generar jar en la carpeta target. Compila tu proyecto y genera el .jar listo para ejecutar 

// pringboot-web-0.0.1-SNAPSHOT.jar, es la aplicación compilada, que incluye: código, dependencias (Spring, Tomcat, etc.) Configuración