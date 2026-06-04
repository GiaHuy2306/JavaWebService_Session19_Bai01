package com.ex01.security.jwt;

import io.jsonwebtoken.Claims;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class TokenServiceTest {

    public static void main(String[] args) {
        TokenService tokenService = new TokenService();
        String username = "testUser";

        // 1. Tạo token
        String token = tokenService.generateAccessToken(username);
        System.out.println("Token: " + token);

        // 2. Validate token hợp lệ
        boolean isValid = tokenService.validateToken(token);
        assert isValid : "FAIL: Token vừa tạo phải hợp lệ!";
        System.out.println("PASS: Token hợp lệ ✓");

        // 3. Kiểm tra subject
        Claims claims = tokenService.extractClaims(token);
        assert username.equals(claims.getSubject()) : "FAIL: Subject không khớp!";
        System.out.println("PASS: Subject đúng = " + claims.getSubject() + " ✓");

        // 4. Kiểm tra thời hạn đúng 15 phút
        Date issuedAt  = claims.getIssuedAt();
        Date expiresAt = claims.getExpiration();
        long diffMinutes = TimeUnit.MILLISECONDS.toMinutes(
                expiresAt.getTime() - issuedAt.getTime()
        );
        assert diffMinutes == 15 : "FAIL: Token không đúng 15 phút, thực tế: " + diffMinutes;
        System.out.println("PASS: Thời hạn đúng " + diffMinutes + " phút ✓");

        // 5. Validate token giả
        boolean fakeValid = tokenService.validateToken("fake.token.here");
        assert !fakeValid : "FAIL: Token giả không được chấp nhận!";
        System.out.println("PASS: Token giả bị từ chối ✓");
    }
}