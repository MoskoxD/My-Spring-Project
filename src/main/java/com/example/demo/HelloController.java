package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class HelloController {

    private final UserRepository userRepository;

    // الربط مع قاعدة البيانات
    public HelloController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/test")
    public String test() {
        return "تم الاتصال بنجاح";
    }

    // حفظ اسم جديد
    @GetMapping("/save/{name}")
    public String save(@PathVariable String name) {
        userRepository.save(new User(name));
        return "تم حفظ المهندس " + name + " بنجاح!";
    }


    // مسح كل الأسماء من قاعدة البيانات
    @GetMapping("/clear")
    public String clear() {
        userRepository.deleteAll();
        return "تم تنظيف قاعدة البيانات بنجاح!";
    }
    @GetMapping("/all")
    public Iterable<User> getAllUsers() {
        return userRepository.findAll();
    }

}