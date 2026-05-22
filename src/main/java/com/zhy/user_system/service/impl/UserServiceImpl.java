package com.zhy.user_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zhy.user_system.common.Result;
import com.zhy.user_system.entity.User;
import com.zhy.user_system.mapper.UserMapper;
import com.zhy.user_system.service.UserService;
import com.zhy.user_system.vo.UserVO;
import org.springframework.stereotype.Service;
import com.zhy.user_system.dto.LoginDTO;
import com.zhy.user_system.dto.RegisterDTO;
import java.util.ArrayList;
import java.util.List;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.zhy.user_system.utils.JwtUtils;
import io.jsonwebtoken.Claims;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }


    @Override
    public Result<UserVO> login(LoginDTO loginDTO) {
        if (loginDTO.getUsername() == null || loginDTO.getUsername().isEmpty()) {
            return Result.fail("用户名不能为空");
        }

        if (loginDTO.getPassword() == null || loginDTO.getPassword().isEmpty()) {
            return Result.fail("密码不能为空");
        }

        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", loginDTO.getUsername());

        User loginUser = userMapper.selectOne(queryWrapper);

        if (loginUser == null) {
            return Result.fail("用户名或密码错误");
        }

        boolean match = passwordEncoder.matches(loginDTO.getPassword(), loginUser.getPassword());

        if (!match) {
            return Result.fail("用户名或密码错误");
        }
        String token = JwtUtils.generateToken(
                loginUser.getId(),
                loginUser.getUsername()
        );

        UserVO userVO = new UserVO(
                loginUser.getId(),
                loginUser.getUsername(),
                loginUser.getEmail(),
                token
        );

        return Result.success("登录成功", userVO);
    }

    @Override
    public Result<String> register(RegisterDTO registerDTO) {

        if (registerDTO.getUsername() == null || registerDTO.getUsername().isEmpty()) {
            return Result.fail("用户名不能为空");
        }

        if (registerDTO.getPassword() == null || registerDTO.getPassword().isEmpty()) {
            return Result.fail("密码不能为空");
        }

        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", registerDTO.getUsername());

        User existUser = userMapper.selectOne(queryWrapper);

        if (existUser != null) {
            return Result.fail("用户名已存在");
        }

        User user = new User();
        user.setUsername(registerDTO.getUsername());
        String encodedPassword = passwordEncoder.encode(registerDTO.getPassword());
        user.setPassword(encodedPassword);
        user.setEmail(registerDTO.getEmail());

        int result = userMapper.insert(user);

        if (result > 0) {
            return Result.success("注册成功", null);
        } else {
            return Result.fail("注册失败");
        }
    }

    @Override
    public Result<List<UserVO>> listUsers() {
        List<User> users = userMapper.selectList(null);

        List<UserVO> userVOList = new ArrayList<>();

        for (User user : users) {
            UserVO userVO = new UserVO(
                    user.getId(),
                    user.getUsername(),
                    user.getEmail()
            );

            userVOList.add(userVO);
        }

        return Result.success("查询成功", userVOList);
    }

    @Override
    public Result<String> updatePassword(Long id, User user) {
        User oldUser = userMapper.selectById(id);

        if (oldUser == null) {
            return Result.fail("用户不存在");
        }

        String encodedPassword = passwordEncoder.encode(user.getPassword());
        oldUser.setPassword(encodedPassword);

        int result = userMapper.updateById(oldUser);

        if (result > 0) {
            return Result.success("密码修改成功", null);
        } else {
            return Result.fail("密码修改失败");
        }
    }

    @Override
    public Result<String> deleteUser(Long id) {
        int result = userMapper.deleteById(id);

        if (result > 0) {
            return Result.success("删除成功", null);
        } else {
            return Result.fail("用户不存在");
        }
    }
    @Override
    public Result<UserVO> getCurrentUser(String token) {
        if (token == null || token.isEmpty()) {
            return Result.fail("未登录");
        }

        try {
            Claims claims = JwtUtils.parseToken(token);

            Long userId = claims.get("userId", Long.class);

            User user = userMapper.selectById(userId);

            if (user == null) {
                return Result.fail("用户不存在");
            }

            UserVO userVO = new UserVO(
                    user.getId(),
                    user.getUsername(),
                    user.getEmail()
            );

            return Result.success("查询成功", userVO);

        } catch (Exception e) {
            return Result.fail("token无效或已过期");
        }
    }
}