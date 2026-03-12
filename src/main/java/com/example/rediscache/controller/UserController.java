package com.example.rediscache.controller;

import com.example.rediscache.entity.User;
import com.example.rediscache.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    @Resource
    private UserService userService;

    // 测试查询缓存：GET http://localhost:8080/users/1
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id){
        long start = System.currentTimeMillis();
        User user = userService.getUserById(id);
        long end=System.currentTimeMillis();
        System.out.println("接口响应耗时："+(end-start)+"ms");
        return user;
    }

    // 测试更新缓存：POST http://localhost:8080/users/update
    // 请求体示例：{"id":1,"username":"zhangsan_new","email":"zhangsan_new@test.com","age":21}
    @PostMapping("/update")
    public User updateUser(@RequestBody User user){
        return userService.updateUser(user);
    }

    // 测试删除缓存：GET http://localhost:8080/users/delete/1
    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return "删除成功";
    }

    // 测试新增用户缓存：POST http://localhost:8080/users/add
    // 请求体示例：{"id":4,"username":"zhaoliu","email":"zhaoliu@test.com
    @PostMapping("/add")
    public User addUser(@RequestBody User user){
        return userService.addUser(user);
    }

    // 清除所有缓存：GET http://localhost:8080/users/clearCache
    @GetMapping("/clearCache")
    public String clearCache(){
        userService.clearAllUserCache();
        return "所有用户缓存已被清除";
    }
}
