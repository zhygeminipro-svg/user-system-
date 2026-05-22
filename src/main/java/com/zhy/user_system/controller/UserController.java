package com.zhy.user_system.controller;

import com.zhy.user_system.entity.User;
import org.springframework.web.bind.annotation.*;
import com.zhy.user_system.dto.LoginDTO;
import com.zhy.user_system.dto.RegisterDTO;
import com.zhy.user_system.common.Result;
import com.zhy.user_system.vo.UserVO;

import com.zhy.user_system.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/users") //表示这个 UserController 里的接口都以 /users 开头。
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public Result<String> register(@RequestBody RegisterDTO registerDTO) { //@RequestBody User user表示前端传来的 JSON 会自动变成 Java 的 User 对象。
        return userService.register(registerDTO);
    }

    @GetMapping
    public Result<List<UserVO>> listUsers() {
        return userService.listUsers();
    }

    @PostMapping("/login")
    public Result<UserVO> login(@RequestBody LoginDTO loginDTO) {
        return userService.login(loginDTO);
    }

    @PutMapping("/{id}/password")
    public Result<String> updatePassword(@PathVariable Long id, @RequestBody User user) { //更新password
        return userService.updatePassword(id, user);
    }

    @DeleteMapping("/{id}") //删掉某个id为id的用户
    public Result<String> deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }

    @GetMapping("/me")
    public Result<UserVO> getCurrentUser(@RequestHeader("Authorization") String token) {
        return userService.getCurrentUser(token);
    }
}
