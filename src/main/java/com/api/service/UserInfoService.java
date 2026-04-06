package com.api.service;

import com.api.generator.entity.GeneratorUserEntity;

public interface UserInfoService {

    void addUserInfo();

    GeneratorUserEntity getUserInfoByUsernameAndPassword(String username, String password);
}
