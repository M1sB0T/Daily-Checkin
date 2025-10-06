package com.bot.dailycheckin.service.Impl;

import com.bot.dailycheckin.entity.Result;
import com.bot.dailycheckin.entity.User;
import com.bot.dailycheckin.mapper.CheckinMapper;
import com.bot.dailycheckin.service.CheckinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CheckinServiceImpl implements CheckinService {

    @Autowired
    private CheckinMapper checkinMapper;

    @Override
    public User increaseCount(User user) {
        checkinMapper.increaseNumber(user);
        //记录一下数值
        int number = user.getNumber();
        System.out.println(number);
        return null;
    }
}
