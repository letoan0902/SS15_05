# Phân tích

`@RestController` dùng để xây dựng API REST trong Spring Boot. Annotation này kết hợp `@Controller` và `@ResponseBody`, giúp dữ liệu trả về từ method được tự động chuyển thành JSON thay vì render HTML.

`@RequestBody` dùng để nhận dữ liệu JSON từ body của HTTP request và ánh xạ vào DTO Java. Nhờ đó endpoint đăng ký và đăng nhập có thể nhận `username`, `password` từ client mobile hoặc SPA một cách rõ ràng.

`ResponseEntity` cho phép tùy chỉnh cả dữ liệu JSON trả về và HTTP Status Code. Trong bài này, đăng ký thành công trả `201`, trùng username trả `409`, đăng nhập đúng trả `200`, sai thông tin trả `401`.
