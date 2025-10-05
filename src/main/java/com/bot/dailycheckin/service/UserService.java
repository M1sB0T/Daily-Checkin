package com.bot.dailycheckin.service;

import com.bot.dailycheckin.entity.User;
import org.springframework.stereotype.Service;

public interface UserService {
    //用户登录
    User Login(User user);

}
