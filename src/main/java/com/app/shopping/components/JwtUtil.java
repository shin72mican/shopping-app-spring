package com.app.shopping.components;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;


@Component
public class JwtUtil {
	private final String secret = "your-very-secure-and-long-secret-key";
	private final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	
	// tokenの作成
	public String generateToken(String userName, String role) {
		return Jwts.builder()
				.subject(userName) // ユーザ識別子
				.claim("role", role)
				.issuedAt(new Date()) // 発行時間
				.expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1時間の有効期限
				.signWith(SECRET_KEY) // 署名の適用
		        .compact();
	}
	
	// tokenから情報の抽出・検証
	public Claims extractUserId(String token) {
		return Jwts.parser()
				.verifyWith(SECRET_KEY)
		        .build()
		        .parseSignedClaims(token)
		        .getPayload();
	}
	
}
