package com.bot.dailycheckin.mapper;

import com.bot.dailycheckin.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Select("select * from user where username = #{username} and password = #{password}")
    User getByUsernameAndPassword(String username, String password);
}
