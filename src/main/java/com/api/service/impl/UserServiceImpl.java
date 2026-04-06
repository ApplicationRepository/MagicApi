package com.api.service.impl;

import cn.hutool.core.util.IdUtil;
import com.api.generator.entity.GeneratorUserEntity;
import com.api.generator.service.GeneratorUserService;
import com.api.service.UserInfoService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.github.javafaker.Faker;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Log4j2
@Service
public class UserServiceImpl implements UserInfoService {


    @Autowired
    private GeneratorUserService generatorUserService;


    @Override
    public void addUserInfo() {
        String locale = Locale.CHINA.toString();
        log.info("locale:{}", locale);
        Faker faker = new Faker(new Locale(locale));
        List<GeneratorUserEntity> generatorUserEntityList = new ArrayList<>(1000);
        for (int i = 0; i < 1000; i++) {
            String firstName = faker.name().firstName();
            String lastName = faker.name().lastName();
            String streetName = faker.address().streetName();
            String city = faker.address().city();
            String zipCode = faker.address().zipCode();
            String email = faker.internet().emailAddress();
            String phoneNumber = faker.phoneNumber().phoneNumber();
            String companyName = faker.company().name();
            GeneratorUserEntity generatorUserEntity = new GeneratorUserEntity();
            generatorUserEntity.setId(IdUtil.getSnowflakeNextId());
            generatorUserEntity.setFirstName(firstName);
            generatorUserEntity.setLastName(lastName);
            generatorUserEntity.setFullName(lastName + firstName);
            generatorUserEntity.setStreetName(streetName);
            generatorUserEntity.setCity(city);
            generatorUserEntity.setZipCode(zipCode);
            generatorUserEntity.setEmail(email);
            generatorUserEntity.setPhoneNumber(phoneNumber);
            generatorUserEntity.setCompanyName(companyName);
            log.info("generatorUserEntity:{}", generatorUserEntity);
            generatorUserEntityList.add(generatorUserEntity);
        }
        this.generatorUserService.saveBatch(generatorUserEntityList);
    }

    @Override
    public GeneratorUserEntity getUserInfoByUsernameAndPassword(String username, String password) {
        LambdaQueryWrapper<GeneratorUserEntity> generatorUserEntityLambdaQueryWrapper = Wrappers.lambdaQuery(GeneratorUserEntity.class)
                .eq(GeneratorUserEntity::getPhoneNumber, username)
                .eq(GeneratorUserEntity::getPhoneNumber, password)
                .last("LIMIT 1");
        return this.generatorUserService.getOne(generatorUserEntityLambdaQueryWrapper);
    }
}
