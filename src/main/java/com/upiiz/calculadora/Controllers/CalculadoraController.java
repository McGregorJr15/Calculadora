package com.upiiz.calculadora.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CalculadoraController {

    // Esta ruta cargará la interfaz de la calculadora
    @GetMapping("/calculadora")
    public String mostrarCalculadora() {
        return "calculadora"; 
    }
}