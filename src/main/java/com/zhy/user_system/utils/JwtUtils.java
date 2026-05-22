package com.zhy.user_system.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;

import java.util.Date;

public class JwtUtils {

    //密钥
    private static final SecretKey SECRET_KEY =
            Keys.hmacShaKeyFor("zhyzhyzhyzhyzhyzhyzhyzhy1234567890abcdef".getBytes());

    //过期时间：1天
    private static final long EXPIRE_TIME = 1000 * 60 * 60 * 24;

    //生成 token
    public static String generateToken(Long userId, String username) {

        return Jwts.builder()
                .setSubject(username)
                .claim("userId", userId)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRE_TIME))
                .signWith(SECRET_KEY)
                .compact();
    }

    //解析 token
    public static Claims parseToken(String token) {

        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }
}