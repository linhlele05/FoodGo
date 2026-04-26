package com.foodgo.backend;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FoodGoApplication {
  public static void main(String[] args) {
    // 🔑 Load biến môi trường từ file .env
    Dotenv dotenv = Dotenv.configure()
        .directory("./backend") // Thử load từ thư mục backend
        .ignoreIfMalformed()
        .ignoreIfMissing()
        .load();
    
    // Nếu không tìm thấy ở ./backend, thử ở thư mục hiện tại
    if (dotenv.entries().isEmpty()) {
        dotenv = Dotenv.configure().ignoreIfMissing().load();
    }

    dotenv.entries().forEach(entry -> {
        System.setProperty(entry.getKey(), entry.getValue());
    });

    System.out.println("🚀 [Dotenv] Đã nạp thành công các biến từ .env");
    SpringApplication.run(FoodGoApplication.class, args);
  }

}
