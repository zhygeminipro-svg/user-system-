package com.zhy.user_system.service;

import com.zhy.user_system.common.Result;
import com.zhy.user_system.entity.User;
import com.zhy.user_system.vo.UserVO;
import com.zhy.user_system.dto.LoginDTO;
import com.zhy.user_system.dto.RegisterDTO;

import java.util.List;

public interface UserService {

    Result<UserVO> login(LoginDTO loginDTO);

    Result<String> register(RegisterDTO registerDTO);

    Result<List<UserVO>> listUsers();

    Result<String> updatePassword(Long id, User user);

    Result<String> deleteUser(Long id);

    Result<UserVO> getCurrentUser(String token);
}