/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sv_service;

import com.repo.UserRepo;
import com.sv_user.Usuarios;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 *
 * @author eduardx_2
 */
@Service
public class ServiceUser {
    
    private final UserRepo user;

    public ServiceUser(UserRepo user) {
        this.user = user;
    }
    
    public Optional<Usuarios> emailCheck(String correo){
        
        return user.emailCheck(correo);
    }
    
}
