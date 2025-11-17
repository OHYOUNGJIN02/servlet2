package com.korit.korit_gov_servlet_study.ch08.User.dao;

import com.korit.korit_gov_servlet_study.ch08.User.Entity.User;
import com.korit.korit_gov_servlet_study.ch08.User.util.ConnectionFactory;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.Optional;

public class UserDao {
    private static UserDao instance;
    private UserDao() {
    }

    public static UserDao getInstance() {
        if (instance == null) {
            instance = new UserDao();
        }
        return instance;
    }

    //username으로 user찾기
    public static Optional<User> findByUsername(String username) {
        String sql = "select user_id, username, password, age, create_dt from user_tb2 where username = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(toUser(rs)); // 사용자 있음
                } else {
                    return Optional.empty();        // 사용자 없음
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return Optional.empty();                // 오류 발생해도 Optional.empty()!
        }
    }

    public static User toUser(ResultSet resultSet) throws SQLException{
        return User.builder()
                .userId(resultSet.getInt("user_id"))
                .username(resultSet.getString("username"))
                .password(resultSet.getString("password"))
                .age(resultSet.getInt("age"))
                .createDt(resultSet.getTimestamp("create_dt").toLocalDateTime())
                .build();
    }

    //유저추가

    public User addUser(User user) {
        String sql = "insert into user_tb2(user_id, username, password, age, create_dt) values (0, ?, ?, ?, now())";

        try (
                Connection con = ConnectionFactory.getConnection();
                PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setInt(3, user.getAge());

            // executeUpdate() 사용: insert는 executeUpdate()가 적합
            ps.executeUpdate();

            // 생성된 ID 가져오기
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    user.setUserId(rs.getInt(1));
                }
            }

            // createDt는 DB 기준으로 현재시간 세팅
            user.setCreateDt(LocalDateTime.now());

            return user;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }}



