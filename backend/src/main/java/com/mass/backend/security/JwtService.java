package com.mass.backend.security;

import com.mass.backend.entity.Empleado;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    private final Key signingKey;

    public JwtService(@org.springframework.beans.factory.annotation.Value("${JWT_SECRET}") String secret) {
        if (secret == null || secret.trim().isEmpty()) {
            throw new IllegalArgumentException("Configura JWT_SECRET");
        }
        byte[] bytes = secret.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        if (bytes.length < 32) {
            throw new IllegalArgumentException("JWT_SECRET requiere al menos 32 bytes");
        }
        this.signingKey = Keys.hmacShaKeyFor(bytes);
    }
    private static final long EXPIRATION = 1000 * 60 * 60 * 8;

    private Key getKey() {
        return signingKey;
    }

    public String generarToken(Empleado empleado) {
        return Jwts.builder()
                .setSubject(empleado.getUsuario())
                .claim("id", empleado.getId())
                .claim("nombre", empleado.getNombre())
                .claim("rol", empleado.getRol())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
    }
}