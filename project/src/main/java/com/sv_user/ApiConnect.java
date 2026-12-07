/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sv_user;

import com.sv_req.LoginUser;
import com.sv_service.ServiceUser;
import jakarta.validation.Valid;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class ApiConnect {
    
    private final ServiceUser user;

    public ApiConnect(ServiceUser user) {
        this.user = user;
    }
    
    @PostMapping("/user/session")
    public ResponseEntity<Usuarios> user(@Valid @RequestBody LoginUser request){
        Optional<Usuarios> usr = user.emailCheck(request.getEmail());
        
        return usr.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
