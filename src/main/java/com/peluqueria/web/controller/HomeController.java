package com.peluqueria.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("titulo", "Inicio");
        model.addAttribute("contenido", "pages/inicio");
        return "layout/base";
    }


    @GetMapping("/servicios")
    public String servicios(Model model) {
        model.addAttribute("titulo", "Servicios");
        model.addAttribute("contenido", "pages/servicios");
        return "layout/base";
    }

    @GetMapping("/galeria")
    public String galeria(Model model) {
        model.addAttribute("titulo", "Galería");
        model.addAttribute("contenido", "pages/galeria");
        return "layout/base";
    }

    @GetMapping("/contacto")
    public String contacto(Model model) {
        model.addAttribute("titulo", "Contacto");
        model.addAttribute("contenido", "pages/contacto");
        return "layout/base";
    }
}
