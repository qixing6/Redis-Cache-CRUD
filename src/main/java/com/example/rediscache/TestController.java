package com.example.rediscache;

import com.example.rediscache.entity.User;
import com.example.rediscache.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {
    @Autowired
    private UserMapper userMapper;

    // 访问：GET http://localhost:8080/test/insert
    @GetMapping("/insert")
    public String testInsert() {
        User user = new User();
        user.setId(999L);
        user.setUsername("test");
        user.setEmail("test@test.com");
        user.setAge(20);
        userMapper.insert(user);
        return "插入成功";
    }
}