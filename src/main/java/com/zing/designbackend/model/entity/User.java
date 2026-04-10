package com.zing.designbackend.model.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 用户
 * @TableName user
 */
@TableName(value ="user")
@Data
public class User implements Serializable {
    /**
     * id
     */
    @TableId(type = IdType.ASSIGN_ID)
    // AUTO会按照1 2 3...来生成id，很容易被爬取数据
    // 可以用AUTO：数据被爬无所谓、内部管理使用、让id短一点
    // ASSIGN_ID可以让Mybatis生成长整型的id
    private Long id;

    /**
     * 账号
     */
    private String userAccount;

    /**
     * 密码
     */
    private String userPassword;

    /**
     * 用户昵称
     */
    private String userName;

    /**
     * 用户头像
     */
    private String userAvatar;

    /**
     * 用户简介
     */
    private String userProfile;

    /**
     * 用户角色：user/admin
     */
    private String userRole;

    /**
     * 会员过期时间
     */
    private Date vipExpireTime;

    /**
     * 会员兑换码
     */
    private String vipCode;

    /**
     * 会员编号
     */
    private Long vipNumber;

    /**
     * 编辑时间
     */
    private Date editTime;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 是否删除
     */
    @TableLogic
    // 来标记该字段就是逻辑删除字段
    // Mybatis会在查询语句中拼接逻辑可查询的条件 isDelete = 0
    private Integer isDelete;

    @TableField(exist = false)
    // 在数据库表中不存在对应字段
    private static final long serialVersionUID = 1L;
}