package com.korit.korit_gov_servlet_study.ch07;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class VaildFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;

        System.out.println("VaildFilter 유저 검증");

        Object principal = httpServletRequest.getSession().getAttribute("principal");

        if (principal != null) {
            System.out.println("이미 존재하는 유저명입니다");
            httpServletResponse.sendRedirect("/ch07/users");
            return;
        }

        filterChain.doFilter(servletRequest, servletResponse);
    }
}

