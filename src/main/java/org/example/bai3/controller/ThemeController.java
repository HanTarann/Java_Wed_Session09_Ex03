package org.example.bai3.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class ThemeController {

    /*
     * PHẦN 1 - PHÂN TÍCH & THIẾT KẾ:
     * // Sử dụng Cookie thay vì Session để dữ liệu tồn tại sau khi đóng trình duyệt.
     * // Chặn XSS bằng cách setHttpOnly(true): JavaScript không thể đọc được Cookie.
     */

    @GetMapping("/")
    public String index(@CookieValue(value = "theme", defaultValue = "light") String theme, Model model) {
        // Trích xuất theme từ Client gửi lên và đưa vào Model
        model.addAttribute("theme", theme);
        return "index";
    }

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("userTheme") String userTheme, HttpServletResponse response) {
        Cookie themeCookie = new Cookie("theme", userTheme);

        // Thiết lập thời hạn 30 ngày (tính bằng giây)
        themeCookie.setMaxAge(30 * 24 * 60 * 60);

        themeCookie.setHttpOnly(true);
        themeCookie.setPath("/");

        response.addCookie(themeCookie);
        return "redirect:/";
    }
}
