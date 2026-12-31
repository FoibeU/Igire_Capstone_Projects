package com.example.demo.service;

import com.example.demo.model.Role;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {
    @Value("${app.jwt.secret}")
    private  String secretkey;

    public String generateToken(String email, Role role){
        Map<String,Object>claim=new HashMap<>();
        claim.put("role",role);


        return Jwts.builder()
                .claims(claim)
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .signWith(getSigningKey())
                .compact();
    }
    public SecretKey getSigningKey(){
        byte [] keyBytes=secretkey.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);

    }
    public String extractUserName (String token){
        return Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(secretkey.getBytes()))
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();

    }
     public boolean isTokenExpired(String token){
      return Jwts.parser()
              .verifyWith(Keys.hmacShaKeyFor(secretkey.getBytes()))
              .build()
              .parseSignedClaims(token)
              .getPayload()
              .getExpiration()
              .before(new Date());
     }
      public boolean validateToken(String email,String token){
        return extractUserName(token).equals(email) && !isTokenExpired(token);

      }




}
