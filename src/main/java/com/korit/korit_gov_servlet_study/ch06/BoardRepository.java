package com.korit.korit_gov_servlet_study.ch06;


import java.util.ArrayList;
import java.util.List;

public class BoardRepository {

    private static BoardRepository instance;
    private List<Board> boardList;

    private BoardRepository() {
        boardList = new ArrayList<Board>();
    }

    public static BoardRepository getInstance() {
        if (instance == null) {
            instance = new BoardRepository();
        }
        return instance;
    }

    public void save(Board board) {
        boardList.add(board);
    }

    public List<Board> findAll() {
        return boardList;
    }
}

