package com.korit.korit_gov_servlet_study.ch08.User.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.korit.korit_gov_servlet_study.ch08.User.Entity.User;
import com.korit.korit_gov_servlet_study.ch08.User.dto.ApiRespDto;
import com.korit.korit_gov_servlet_study.ch08.User.dto.SignupReqDto;
import com.korit.korit_gov_servlet_study.ch08.User.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

@WebServlet("/ch08/user/*")
public class UserServlet extends HttpServlet {



    private UserService userService;
    private ObjectMapper objectMapper;


    @Override
    public void init() throws ServletException {
        userService = UserService.getInstance();
        objectMapper = new ObjectMapper();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //전체 조회, username 조회, keyword 조회
        //파라미터가 없으면 전체 조회, username 파라미터가 있으면 username 조회
        //keyword가 있으면 keyword 조회

        String username = req.getParameter("username");
        String keyword = req.getParameter("keyword");
        ApiRespDto<?> apiRespDto = null;
        if (username != null){
            //username 조회
            Optional<User> foundUser = userService.findByUsername(username);
            if (foundUser.isPresent()){
                apiRespDto = ApiRespDto.<User>builder()
                        .status("success")
                        .message(username + " 회원 조회 완료")
                        .body(foundUser.get())
                        .build();
            }
        }else if (keyword != null){
            //키워드 조회
        } else {
            //전체 조회

        }//11

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding(StandardCharsets.UTF_8.name());

        SignupReqDto signupReqDto = objectMapper.readValue(req.getReader(), SignupReqDto.class);

        ApiRespDto<?> apiRespDto;

        if (userService.isduplicatedUsername(signupReqDto.getUsername())) {
            apiRespDto = ApiRespDto.<String>builder()
                    .status("failed")
                    .message(signupReqDto.getUsername() + " 은 이미 사용중인 이름 입니다")
                    .body(null)
                    .build();

        } else {
            User user = userService.addUser(signupReqDto);

            apiRespDto = ApiRespDto.<User>builder()
                    .status("success")
                    .message("회원가입 됐음")
                    .body(user)
                    .build();
        }

        objectMapper.writeValue(resp.getWriter(), apiRespDto);
    }
}
