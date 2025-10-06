package com.bot.dailycheckin.controller;

import com.bot.dailycheckin.entity.Result;
import com.bot.dailycheckin.entity.User;
import com.bot.dailycheckin.service.CheckinService;
import com.bot.dailycheckin.utils.BaseContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class CheckinController {
    @Autowired
    private CheckinService checkinService;

    //每点击一次按钮，使数据库对应字段即道具数量增加
    @PostMapping("/checkin")
    public Result checkin(@RequestBody User user) {
        try{
            //Long currentUserId = BaseContext.getCurrentId();
            checkinService.increaseCount(user);
            return Result.success("签到成功");
        }catch (Exception e){
            return Result.error("签到失败");
        }
    }
}
