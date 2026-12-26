package com.alejandra.curso.springboot.webapp.springboot_web.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alejandra.curso.springboot.webapp.springboot_web.models.dto.ParamDto;
import com.alejandra.curso.springboot.webapp.springboot_web.models.dto.ParamMixDto;

import jakarta.servlet.http.HttpServletRequest;

@RestController

@RequestMapping("/api/params")
public class RequestsParamsController {

    @GetMapping("/foo")
    public ParamDto foo(@RequestParam(required = false) String message) { // pasar parametros desde el request, (formulario, url, query string)

        ParamDto param = new ParamDto();
        param.setMessage(message);
        return param;
    }


    @GetMapping("/bar")
    public ParamMixDto bar(@RequestParam String text, @RequestParam Integer code) { 

        ParamMixDto params = new ParamMixDto();

        params.setMessage(text);
        params.setCode(code);

        return params;
    }


    // objeto nativo de donde se extraen los parametros y todo lo relacionado al request, las cabeceras, las sesiones,  etc.
    @GetMapping("/request")
    public ParamMixDto request(HttpServletRequest request) {

        Integer code = 0;
        
        try {
            Integer.parseInt(request.getParameter("code"));
        } catch (NumberFormatException e) {
        }

        ParamMixDto params = new ParamMixDto();
        params.setCode(code);
        params.setMessage(request.getParameter("message"));

        return params;
    }

}
