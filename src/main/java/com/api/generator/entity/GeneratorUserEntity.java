package com.api.generator.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author administrator
 * @since 2026-04-06 16:23:12
 */
@Getter
@Setter
@ToString
@TableName("t_user")
@Accessors(chain = true)
public class GeneratorUserEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("city")
    private String city;

    @TableField("company_name")
    private String companyName;

    @TableField("email")
    private String email;

    @TableField("first_name")
    private String firstName;

    @TableField("full_name")
    private String fullName;

    @TableField("last_name")
    private String lastName;

    @TableField("phone_number")
    private String phoneNumber;

    @TableField("street_name")
    private String streetName;

    @TableField("zip_code")
    private String zipCode;
}
