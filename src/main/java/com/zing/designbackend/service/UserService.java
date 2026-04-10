package com.zing.designbackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zing.designbackend.model.dto.user.UserQueryRequest;
import com.zing.designbackend.model.entity.User;
import com.zing.designbackend.model.vo.LoginUserVO;
import com.zing.designbackend.model.vo.UserVO;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @author Zing
 * @description 针对表【user(用户)】的数据库操作Service
 * @createDate 2025-04-03 11:30:21
 */
public interface UserService extends IService<User> {

    /**
     * 用户注册
     *
     * @param userAccount   用户账户
     * @param userPassword  用户密码
     * @param checkPassword 校验密码
     * @return 新用户 id
     */
    long userRegister(String userAccount, String userPassword, String checkPassword);

    /**
     * 用户登录
     *
     * @param userAccount  用户账户
     * @param userPassword 用户密码
     * @param request
     * @return 脱敏后的用户信息
     */
    LoginUserVO userLogin(String userAccount, String userPassword, HttpServletRequest request);

    /**
     * 对密码进行加盐加密
     *
     * @param userPassword
     * @return
     */
    String getEncryptPassword(String userPassword);

    /**
     * 获取当前登录用户
     *
     * @param request
     * @return
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * 返回脱敏后登录用户的信息
     *
     * @param user
     * @return
     */
    LoginUserVO getLoginUserVO(User user);

    /**
     * 返回脱敏后用户的信息
     *
     * @param user
     * @return
     */
    UserVO getUserVO(User user);

    /**
     * 返回脱敏后的用户信息列表
     *
     * @param userList
     * @return 脱敏后的用户信息列表
     */
    List<UserVO> getUserVOList(List<User> userList);

    /**
     * 用户注销
     *
     * @param request
     * @return
     */
    boolean userLogout(HttpServletRequest request);

    /**
     * 获取查询条件
     * @param userQueryRequest
     * @return
     */
    QueryWrapper<User> getQueryWrapper(UserQueryRequest userQueryRequest);

    /**
     * 判断用户是否是 admin
     * @param user
     * @return
     */
    boolean isAdmin(User user);

    /**
     * 兑换会员
     *
     * @param user    登录用户
     * @param vipCode 会员兑换码
     * @return 是否兑换成功
     */
    boolean exchangeVip(User user, String vipCode);
}
