package com.korit.korit_gov_servlet_study.ch08.User.util;

import com.korit.korit_gov_servlet_study.ch08.User.config.DBConfig;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    public static Connection getConnection() throws SQLException{
        return (Connection) DriverManager.getConnection(DBConfig.URL, DBConfig.USERNAME, DBConfig.PASSWORD);
        }
    }