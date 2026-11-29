package com.example.device.interceptor;

import com.example.device.exception.UnauthorizedException;
import com.example.device.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private final JwtUtil jwtUtil;

    public AuthInterceptor(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String header = request.getHeader("Authorization");
        if (header == null || !header.startsWith("Bearer ")) {
            throw new UnauthorizedException("未登录，请先登录");
        }

        String token = header.substring(7);
        try {
            Long userId = jwtUtil.parseToken(token);
            request.setAttribute("userId", userId);
        } catch (Exception e) {
            throw new UnauthorizedException("登录已过期，请重新登录");
        }
        return true;
    }
}
