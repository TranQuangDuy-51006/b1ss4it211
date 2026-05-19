package org.example.bt1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Bt1Application {
//    phần 1:
//    movies.toString() chỉ chuyển List thành chuỗi text.
//Do class Movie không ghi đè toString(), Java dùng Object.toString() mặc định nên trả về dạng:
//
//Movie@3a1b2c3d
//
//Vì vậy client nhận được:
//
//[Movie@3a1b2c3d, Movie@4f2e1a0b]
//
//đây không phải JSON hợp lệ nên frontend không parse được.
//Cần trả về List<Movie> thay vì String để Spring Boot tự chuyển sang JSON bằng Jackson.
    public static void main(String[] args) {
        SpringApplication.run(Bt1Application.class, args);
    }

}
