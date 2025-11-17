package com.korit.korit_gov_servlet_study.ch06;

import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

@WebServlet("/ch06/boards")
public class BoardServlet extends HttpServlet {

    private Gson gson = new Gson();
    private BoardRepository boardRepository = BoardRepository.getInstance();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        BufferedReader reader = req.getReader();
        Board board = gson.fromJson(reader, Board.class);

        boardRepository.save(board);

        Response response = new Response("게시글 작성 완료");

        resp.setContentType("application/json");
        resp.getWriter().write(gson.toJson(response));
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Board> boards = boardRepository.findAll();

        resp.setContentType("application/json");
        resp.getWriter().write(gson.toJson(boards));
    }
}
