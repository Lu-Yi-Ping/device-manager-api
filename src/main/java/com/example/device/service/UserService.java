package com.example.device.service;

import com.example.device.dto.LoginRequest;
import com.example.device.dto.RegisterRequest;
import com.example.device.entity.User;
import com.example.device.exception.BusinessException;
import com.example.device.mapper.UserMapper;
import com.example.device.util.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();


    public UserService(UserMapper userMapper, JwtUtil jwtUtil) {
        this.userMapper = userMapper;
        this.jwtUtil = jwtUtil;
    }

    public Long register(RegisterRequest req) {
        if (req.getUsername() == null || req.getUsername().isBlank()) {
            throw new BusinessException("用户名不能为空");
        }
        if (req.getPassword() == null || req.getPassword().length() < 6) {
            throw new BusinessException("密码不能少于 6 位");
        }
        if (userMapper.selectByUsername(req.getUsername()) != null) {
            throw new BusinessException("用户名已被注册");
        }

        User user = new User();
        user.setUsername(req.getUsername());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setNickname(req.getNickname());
        userMapper.insert(user);
        return user.getId();
    }

    public String login(LoginRequest req) {
        User user = userMapper.selectByUsername(req.getUsername());
        if (user == null || !encoder.matches(req.getPassword(), user.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }
        return jwtUtil.createToken(user.getId());

    }
}
