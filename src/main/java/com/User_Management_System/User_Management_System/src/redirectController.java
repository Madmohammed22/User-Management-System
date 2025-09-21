package com.User_Management_System.User_Management_System.src;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/login")
public class redirectController {
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    private final UserRepository userRepository;

    public redirectController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping
    public User test_create_user(@RequestBody User user){
        logger.info("user : {}", user.getName());
        return userRepository.save(user);
    }

    @GetMapping
    public User test(){
        return "hello";
    }
}
