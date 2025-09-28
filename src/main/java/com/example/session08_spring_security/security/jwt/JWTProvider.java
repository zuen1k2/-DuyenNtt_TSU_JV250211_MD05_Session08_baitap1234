package com.example.session08_spring_security.security.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JWTProvider {
    String secret ="secret";
    long expirationTime = 1000*60*15;
    public String generateToken(String username){
   Date expirationDate = new Date(new Date().getTime()+expirationTime);
        return Jwts
                .builder()
                .setSubject(username)
                .setExpiration(expirationDate)
                .signWith(SignatureAlgorithm.HS256, secret)
                .compact();
    }
    public boolean validateToken(String token){
        return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody() != null;
    }
    public String getUsername(String token){
        return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody().getSubject();

    }
}
