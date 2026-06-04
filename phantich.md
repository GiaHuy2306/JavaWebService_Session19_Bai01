Người dùng phải đăng nhập lại sau 30s vì đoạn

```angular2html
private final long ACCESS_TOKEN_EXPIRATION_MS = TimeUnit.SECONDS.toMillis(30);
```

Nó đang để TimeUnit.SECONDS.toMillis(30) chuyển từ 30s -> 30000ms nên token sẽ hết hạn sau 30s
thay vì 15p như yêu cầu.

=> Người dùng sẽ văng ra ngoài liên tục vì mỗi request sau 30s sẽ trả về lỗi ExpiredJwtException