/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sv_web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author eduardx_2
 */
@Controller
@RequestMapping("/home")
public class PagAuth {
    
    @GetMapping("/dashboard")
    public String dashboard(){
        return "forward:/pages/dashboard.html";
    }
    
    @GetMapping("/session")
    public String user(){
        return "forward:/pages/usuarios.html";
    }
}
