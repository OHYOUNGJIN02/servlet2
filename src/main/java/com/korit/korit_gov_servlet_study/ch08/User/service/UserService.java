package com.korit.korit_gov_servlet_study.ch08.User.service;

import com.korit.korit_gov_servlet_study.ch08.User.Entity.User;
import com.korit.korit_gov_servlet_study.ch08.User.dao.UserDao;
import com.korit.korit_gov_servlet_study.ch08.User.dto.SignupReqDto;

import java.util.Optional;

public class UserService {
    private static UserService instance;

    private UserService() {


    }
    public static UserService getInstance() {
        if (instance == null){
            instance = new UserService();
        }
        return instance;
    }

    public Optional<User> findByUsername(String username){
        return UserDao.findByUsername(username);
    }

    public boolean isduplicatedUsername(String username){
        //중복인지 아닌지 판단하려면 가져온 username의 값을 가지고 있는 유저가 있는지 확인
        Optional <User> foundUser = UserDao.findByUsername(username);
        return foundUser.isPresent();
    }

    //추가하는 메소드

    public User addUser(SignupReqDto signupReqDto) {

        User user = User.builder()
                .username(signupReqDto.getUsername())
                .password(signupReqDto.getPassword())
                .build();

        return user;

    }


}


