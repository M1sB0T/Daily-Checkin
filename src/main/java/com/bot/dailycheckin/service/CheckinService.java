package com.bot.dailycheckin.service;

import com.bot.dailycheckin.entity.Result;
import com.bot.dailycheckin.entity.User;

public interface CheckinService {
    User increaseCount(User user);
}
