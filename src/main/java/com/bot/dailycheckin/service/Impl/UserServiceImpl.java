package com.bot.dailycheckin.service.Impl;

import com.bot.dailycheckin.entity.User;
import com.bot.dailycheckin.mapper.UserMapper;
import com.bot.dailycheckin.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User Login(User user) {
        return userMapper.getByUsernameAndPassword(user.getUsername(), user.getPassword());//需要修改，这样写貌似只能传递回username和password
    }
}
