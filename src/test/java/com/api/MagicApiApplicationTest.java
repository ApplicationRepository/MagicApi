package com.api;


import com.api.service.UserInfoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = MagicApiApplication.class)
class MagicApiApplicationTest {

    @Autowired
    private UserInfoService userInfoService;

    @Test
    public void addUserInfo() {
        this.userInfoService.addUserInfo();
    }

}
