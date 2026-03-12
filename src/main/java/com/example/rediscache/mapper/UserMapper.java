package com.example.rediscache.mapper;

import com.example.rediscache.entity.User;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

@Repository
public interface UserMapper {
        // 新增用户
        @Insert("INSERT INTO user (username, email, age) VALUES (#{username}, #{email}, #{age})")
        @Options(useGeneratedKeys = true, keyProperty = "id")  // 自增主键回填
        int insert(User user);

        // 根据ID查询
        @Select("SELECT id, username, email, age FROM user WHERE id = #{id}")
        User selectById(Long id);

        // 根据ID更新
        @Update("UPDATE user SET username = #{username}, email = #{email}, age = #{age} WHERE id = #{id}")
        int updateById(User user);

        // 根据ID删除
        @Delete("DELETE FROM user WHERE id = #{id}")
        int deleteById(Long id);
    }
