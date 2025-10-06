package com.bot.dailycheckin.controller;

import com.bot.dailycheckin.entity.Result;
import com.bot.dailycheckin.entity.User;
import com.bot.dailycheckin.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class LoginController {

    @Autowired
    private UserService userService;

    //登录功能
    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        User u =userService.Login(user);
        return u!=null?Result.success(user):Result.error("wrong password or username");
    }

}
