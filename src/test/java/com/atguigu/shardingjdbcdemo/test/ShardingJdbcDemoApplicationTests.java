package com.atguigu.shardingjdbcdemo.test;

import com.atguigu.shardingjdbcdemo.entity.User;
import com.atguigu.shardingjdbcdemo.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @author admin
 */
@SpringBootTest
public class ShardingJdbcDemoApplicationTests {
    @Autowired
    private UserMapper userMapper;
    /**
     * 写入数据的测试
     */
    @Test
    public void testInsert(){
        User user = new User();
        user.setUname("张三丰");
        userMapper.insert(user);
    }
    //进行读取数据，使用负载均衡的算法读取
    @Test
    public void testSelect(){
        for (int i = 0; i < 100; i++) {
            userMapper.selectById(1);
        }
    }

    @Transactional//开启事务
    @Test
    public void testTrans(){

        User user = new User();
        user.setUname("铁锤");
        userMapper.insert(user);

        List<User> users = userMapper.selectList(null);
    }

}
