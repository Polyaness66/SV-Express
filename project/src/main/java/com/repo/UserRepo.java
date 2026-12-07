/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.repo;

import com.sv_user.Usuarios;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *curl -X POST http://127.0.0.1:9095/api/user/session \ -H "Content-Type:
 * application/json" \ -d '{"email":"jp3@gmail.com","password": "123456789"}'
 * {'si':'ok'}%
 * @author eduardx_2
 */

@Repository
public interface UserRepo extends JpaRepository<Usuarios, Long>{
    @Query("SELECT u FROM Usuarios u WHERE u.correo = :correo")
    Optional<Usuarios> emailCheck(@Param("correo") String correo);
}
