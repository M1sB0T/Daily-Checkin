package com.bot.dailycheckin.mapper;

import com.bot.dailycheckin.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface CheckinMapper {
    //道具数量增加
    @Update("update dailycheck.user set number = number + 2 where id = #{id}")
    User increaseNumber(User user);
}
