/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sv_user;

import com.sv_req.LoginUser;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sv_req.User;



@RestController
@RequestMapping("/api")
public class ApiConnect {
    
    private final User userService;

    public ApiConnect(User userService) {
        this.userService = userService;
    }
    
    @PostMapping("/user/session")
    public ResponseEntity<Usuarios> user(@Valid @RequestBody LoginUser request){
        Usuarios dat = userService.bs_tablas_data_user(request.getEmail());
        //System.out.println(dat.getCorreo();
        return ResponseEntity.ok(dat);
    }
}
