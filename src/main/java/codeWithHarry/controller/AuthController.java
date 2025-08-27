package codeWithHarry.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import codeWithHarry.entity.User;
import codeWithHarry.services.UserServices;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserServices service;

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        User logiiiin = service.login(user.getEmailId(), user.getPassword());
        if (logiiiin != null) {
            return "Login successful! Welcome " +""+user.getEmailId()+""+user.getPassword();
        } else {
            return "Invalid email or password!";
        }
    }
}
