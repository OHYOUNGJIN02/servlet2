package com.korit.korit_gov_servlet_study.ch08.User.dto;

import com.korit.korit_gov_servlet_study.ch08.User.Entity.User;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder


public class SignupReqDto {
    private String username;
    private String password;
    private int age;

    public User toEntity(){
        return User.builder()
                .username(username)
                .password(password)
                .age(age)
                .build();
    }
}
