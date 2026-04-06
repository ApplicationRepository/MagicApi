package com.api;

import cn.hutool.system.SystemUtil;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;
import com.baomidou.mybatisplus.generator.fill.Column;
import com.baomidou.mybatisplus.generator.fill.Property;
import org.apache.ibatis.annotations.Mapper;

import java.nio.file.Paths;
import java.util.Collections;

public class CodeGenerator {

    private static final String URL = "jdbc:mysql://47.76.76.98:3306/magic_api";

    private static final String USERNAME = "root";

    private static final String PASSWORD = "root";

    public static void main(String[] args) {
        FastAutoGenerator.create(URL, USERNAME, PASSWORD)
                .globalConfig(builder -> builder
                        .author(SystemUtil.getUserInfo().getName())
                        .outputDir(Paths.get(System.getProperty("user.dir")) + "/src/main/java")
                        .commentDate("yyyy-MM-dd HH:mm:ss")
                        .disableOpenDir()
                ).packageConfig(builder -> builder
                        .parent("com.api.generator")
                        .entity("entity")
                        .mapper("mapper")
                        .service("service")
                        .serviceImpl("service.impl")
                        .xml("mapper")
                        .pathInfo(Collections.singletonMap(OutputFile.xml, Paths.get(System.getProperty("user.dir")) + "/src/main/resources/mapper"))
                ).strategyConfig(
                        builder -> builder.addTablePrefix("t_", "c_")
                                .build()
                ).strategyConfig(builder -> builder.entityBuilder()
                        .enableChainModel()
                        .enableLombok()
                        .enableRemoveIsPrefix()
                        .enableTableFieldAnnotation()
                        .enableFileOverride()
                        .naming(NamingStrategy.no_change)
                        .columnNaming(NamingStrategy.underline_to_camel)
                        .addTableFills(new Column("create_time", FieldFill.INSERT))
                        .addTableFills(new Column("update_time", FieldFill.INSERT))
                        .addTableFills(new Property("createTime", FieldFill.INSERT_UPDATE))
                        .addTableFills(new Property("updateTime", FieldFill.INSERT_UPDATE))
                        .idType(IdType.AUTO)
                        .formatFileName("Generator%sEntity")
                        .build()
                ).strategyConfig(builder -> builder
                        .controllerBuilder().disable().build()
                ).strategyConfig(builder -> builder.serviceBuilder()
                        .enableFileOverride()
                        .formatServiceFileName("Generator%sService")
                        .formatServiceImplFileName("Generator%sServiceImpl")
                        .build()
                ).strategyConfig(builder -> builder.mapperBuilder()
                        .enableFileOverride()
                        .mapperAnnotation(Mapper.class)
                        .enableBaseResultMap()
                        .enableBaseColumnList()
                        .formatMapperFileName("Generator%sMapper")
                        .formatXmlFileName("Generator%sMapper")
                        .build()
                ).templateEngine(new FreemarkerTemplateEngine())
                .execute();
    }
}
