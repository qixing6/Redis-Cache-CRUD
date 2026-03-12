package com.example.rediscache;

import com.example.rediscache.entity.User;
import com.example.rediscache.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class RedisCacheApplicationTests {

    @Autowired
    private UserMapper userMapper;

    // 纯测试insert方法
    @Test
    public void testInsert() {
        // 1. 创建测试用户
        User user = new User();
        user.setUsername("test_mp");
        user.setEmail("test_mp@163.com");
        user.setAge(25);

        // 2. 执行插入（打印返回值：1=成功，0=失败）
        int result = userMapper.insert(user);
        System.out.println("插入结果：" + result);
        System.out.println("插入后的用户ID：" + user.getId());  // 自增主键会自动回填

        // 3. 验证查询（插入后立即查，确认数据落地）
        User queryUser = userMapper.selectById(user.getId());
        System.out.println("查询结果：" + queryUser);
    }
}
