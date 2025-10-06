package com.bot.dailycheckin.filter;

import com.alibaba.fastjson.JSON;
import com.bot.dailycheckin.entity.Result;
import com.bot.dailycheckin.utils.BaseContext;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.AntPathMatcher;

import java.io.IOException;

@Slf4j
@WebFilter(filterName = "LoginCheckFilter",urlPatterns = "/*")
public class LoginCheckFilter implements Filter {

    public static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        HttpServletRequest request = (HttpServletRequest) servletRequest;

        //获取本次请求的URI
        String requestURI = request.getRequestURI();

        //不需要处理的请求路径
        String[] urls = new String[]{
                "/login"
        };

        //判断本次请求是否需要处理（检查登陆状态）
        boolean check = check(urls, requestURI);

        //如果不需要处理，直接放行
        if (check) {
            filterChain.doFilter(request, response);
            return;
        }

        //若需要处理，则判断登陆状态，如果已登录则放行
        if(request.getSession().getAttribute("employee") != null){
            //log.info("用户已经登录，用户id为:{}喵~",request.getSession().getAttribute("employee"));

            Long empId = (Long) request.getSession().getAttribute("employee");
            BaseContext.setCurrentId(empId);

            filterChain.doFilter(request, response);
            return;
        }

        //未登录时的处理
        if(request.getSession().getAttribute("user") != null){
            //log.info("用户已经登录，用户id为:{}喵~",request.getSession().getAttribute("user"));

            Long userId = (Long) request.getSession().getAttribute("user");
            BaseContext.setCurrentId(userId);

            filterChain.doFilter(request, response);
            return;
        }

        //5.如果未登录则返回未登录的结果,通过输出流方式，向客户端页面响应数据
        response.getWriter().write(JSON.toJSONString(Result.error("NOTLOGIN")));
        //log.info("拦截成功");
        return;
    }

    //用于路径匹配
    public boolean check(String[] urls, String requestURI) {
        for (String url : urls) {
            boolean match = PATH_MATCHER.match(url, requestURI);
            if (match) { return true; }
        }
        return false;
    }
}
