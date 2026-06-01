# Phân tích logic

## 1. Vai trò của @RestController

`@RestController` dùng để xây dựng REST API trong Spring Boot.

Khi một class được đánh dấu bằng `@RestController`, dữ liệu trả về từ các method sẽ được ghi trực tiếp vào HTTP response body, thường ở dạng JSON.

Vì vậy, backend không cần render HTML mà có thể giao tiếp trực tiếp với mobile app hoặc frontend thông qua JSON.

## 2. Vai trò của @RequestBody

`@RequestBody` dùng để nhận dữ liệu từ phần body của HTTP request.

Khi client gửi JSON, Spring Boot sẽ tự động chuyển JSON đó thành object Java tương ứng, ví dụ `RegisterRequest` hoặc `LoginRequest`.

Ví dụ client gửi:

```json
{
  "username": "admin",
  "password": "123456"
}
```

Spring Boot có thể chuyển dữ liệu này thành DTO để xử lý trong controller.

## 3. Vai trò của ResponseEntity

`ResponseEntity` dùng để trả về cả dữ liệu JSON và HTTP Status Code tùy chỉnh.

Ví dụ:

- Đăng ký thành công trả về `201 Created`
- Username đã tồn tại trả về `409 Conflict`
- Đăng nhập sai trả về `401 Unauthorized`
- Đăng nhập thành công trả về `200 OK`

Nhờ `ResponseEntity`, REST API có thể phản hồi rõ ràng và đúng chuẩn hơn.

## 4. Vai trò của PasswordEncoder

`PasswordEncoder` dùng để mã hóa mật khẩu trước khi lưu và kiểm tra mật khẩu khi đăng nhập.

Khi đăng ký, mật khẩu plain text sẽ được mã hóa bằng BCrypt rồi mới lưu vào hệ thống.

Khi đăng nhập, hệ thống dùng `passwordEncoder.matches(rawPassword, encodedPassword)` để kiểm tra mật khẩu người dùng nhập có khớp với mật khẩu đã mã hóa hay không.

## 5. Kết luận

Để xây dựng Auth API chuẩn RESTful, cần dùng `@RestController` để trả JSON, `@RequestBody` để nhận JSON, `ResponseEntity` để trả status code phù hợp và `PasswordEncoder` để bảo vệ mật khẩu người dùng.