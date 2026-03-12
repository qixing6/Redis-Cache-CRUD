package com.example.rediscache.service;

import com.example.rediscache.entity.User;
import com.example.rediscache.mapper.UserMapper;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Resource
    private UserMapper userMapper;

    /**
     * 查询用户：优先缓存，无则查库并写入缓存
     * Cacheable；先查缓存，value即缓存的名称，也可看出是缓存分组;key即是缓存的key
     */
    @Cacheable(value="userCache",key="#id")
    public User getUserById(Long id){
        System.out.println("执行数据库查询，用户ID："+id);
        //Mybatis-plus内置的根据ID查询方法
        return userMapper.selectById(id);
    }
    /**
     * 更新用户：更新数据库后同步更新缓存
     */
    @CachePut(value="userCache",key="#user.id")
    public User updateUser(User user){
        userMapper.updateById(user);
        System.out.println("更新用户并同步缓存，用户ID："+user.getId());
        return user;
    }
    /**
     * 删除用户：删除数据库后清除缓存
     */
    @CacheEvict(value="userCache",key="#id")
    public void deleteUser(Long id){
        userMapper.deleteById(id);
        System.out.println("删除用户并清除缓存，用户ID："+id);
    }
    /**
     * 添加用户：新增后写入缓存
     */
    @CachePut(value="userCache",key="#user.id")
    public User addUser(User user){
        userMapper.insert(user);
        System.out.println("新增用户并写入缓存，用户ID:"+user.getId());
        return user;
    }
    /**
     * 清除所有用户缓存
     */
    @CacheEvict(value="userCache",allEntries = true)
    public void clearAllUserCache(){
        System.out.println("清楚所有用户缓存");
    }
}
