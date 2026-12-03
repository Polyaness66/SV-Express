/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sv_req;

import com.sv_user.Usuarios;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import org.springframework.stereotype.Repository;

/**
 *
 * @author eduardx_2
 */
@Repository
public class User {

    private final EntityManager entityManager;

    public User(EntityManager entityManager) {
        this.entityManager = entityManager;
    }
    
    public Usuarios bs_tablas_data_user(String correo){
        TypedQuery<Usuarios> userQuery = entityManager.createQuery(
                "SELECT u FROM Usuarios u WHERE u.correo = :correo",
                Usuarios.class
        );
        userQuery.setParameter("correo", correo);
        return userQuery.getResultStream().findFirst().orElse(null);
    }
    
    private static boolean checkOnpass(char[] password, String hash) throws NoSuchAlgorithmException, InvalidKeySpecException{
        String[] datahash = hash.split(":"); //datahash divide en dos partes el string, obtiene salt y hash
        KeySpec spec = new PBEKeySpec(password,Base64.getDecoder().decode(datahash[0]),65536,128);
        SecretKeyFactory keyFactAlght = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] hashV = keyFactAlght.generateSecret(spec).getEncoded();
        Arrays.fill(password, '\0');
        return java.security.MessageDigest.isEqual(Base64.getDecoder().decode(datahash[1]), hashV);
    }

}
