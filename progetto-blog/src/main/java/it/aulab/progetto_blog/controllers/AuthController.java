package it.aulab.progetto_blog.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;


@Controller 
@RequestMapping("/")
public class AuthController {

    @GetMapping("login")
    public String login(Model model) {
        model.addAttribute("title","login");
        return "login";
    }
    

}
