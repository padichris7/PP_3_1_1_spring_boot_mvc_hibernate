package com.project.spring_boot_mvc_hibernate.controller;

import com.project.spring_boot_mvc_hibernate.model.User;
import com.project.spring_boot_mvc_hibernate.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getUsers());
        return "users";
    }

    @GetMapping("/userForm")
    public String showForm(@RequestParam(required = false) Long id, Model model) {
        System.out.println(">>> Контроллер: Загрузка формы. ID = " + id);

        if (id != null) {
            User user = userService.getUserById(id);
            if (user == null) {
                return "redirect:/users";
            }
            model.addAttribute("user", user);
        } else {
            model.addAttribute("user", new User());
        }
        System.out.println(">>> Модель готова, возвращаем userForm");
        return "userForm";
    }

    @PostMapping("/saveUser")
    public String saveUser(@ModelAttribute("user") User user, RedirectAttributes redirectAttributes) {
        System.out.println(">>> Сохраняем пользователя: " + user);
        userService.saveUser(user);
        redirectAttributes.addFlashAttribute("message", "Пользователь успешно добавлен!");
        return "redirect:/users";
    }

    @PostMapping("/deleteUser")
    public String deleteUser(@RequestParam Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }
}
