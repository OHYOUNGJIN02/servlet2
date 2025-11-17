package com.korit.korit_gov_servlet_study.ch07;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.korit.korit_gov_servlet_study.ch03.SuccessResponse;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ch07/users")

public class UserServlet extends HttpServlet {
    private UserService userService;
    private Gson gson;

    @Override
    public void init() throws ServletException {
        gson = new GsonBuilder().create();
        userService = UserService.getInstance();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        SignupReqDto signupReqDto = new Gson().fromJson(req.getReader(), SignupReqDto.class);
        resp.setContentType("application/json");
        if (userService.isDuplicatedUsername(signupReqDto.getUsername())) {
            SuccessResponse<String> successResponse = SuccessResponse.<String>builder()
                    .message("중복됐음")
                    .status(200)
                    .body(signupReqDto.getUsername())
                    .build();

            String json = gson.toJson(successResponse);
            resp.getWriter().write(json);
            return;
        }
        User user = userService.addUser(signupReqDto);
        SuccessResponse<User> successResponse = SuccessResponse.<User>builder()
                .status(200)
                .message("회원가입완료")
                .body(user)
                .build();



    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        if (username != null || !username.isBlank()) {

        }
    }

}
