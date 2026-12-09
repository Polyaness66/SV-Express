/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.login;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 *
 * @author eduardx_2
 */
public class UserMod {
    
    
    public static String cifradate_pkbd(char[] pass) throws NoSuchAlgorithmException, InvalidKeySpecException{
        //uso de PBKDF2, es ampliamente utilizado,Aplica una función pseudoaleatoria, como HMAC
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];//el valor de la salt se puede modificar,16,32,64, no cambia ni genera más seguridad
        random.nextBytes(salt);
        KeySpec dataKey = new PBEKeySpec(pass,salt,65536,128);//contraseña,salt,iteraciones,longitud
        SecretKeyFactory key = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] hashing = key.generateSecret(dataKey).getEncoded();
        Arrays.fill(pass, '\0');
        return Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(hashing);
    }
    //validate pass
    public static boolean checkOnpass(char[] password, String hash) throws NoSuchAlgorithmException, InvalidKeySpecException{
        String[] datahash = hash.split(":"); //datahash divide en dos partes el string, obtiene salt y hash
        KeySpec spec = new PBEKeySpec(password,Base64.getDecoder().decode(datahash[0]),65536,128);
        SecretKeyFactory keyFactAlght = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] hashV = keyFactAlght.generateSecret(spec).getEncoded();
        Arrays.fill(password, '\0');
        return java.security.MessageDigest.isEqual(Base64.getDecoder().decode(datahash[1]), hashV);
    }
}
