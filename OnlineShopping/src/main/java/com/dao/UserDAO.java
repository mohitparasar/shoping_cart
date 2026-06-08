 package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.db.DBConnection;
import com.model.User;

public class UserDAO {

    Connection con = DBConnection.getConnection();

    public boolean registerUser(User user) {

        try {

            String sql =
                    "insert into users(name,email,password) values(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,user.getName());
            ps.setString(2,user.getEmail());
            ps.setString(3,user.getPassword());

            return ps.executeUpdate()>0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public User loginUser(String email,String password) {

        try {

            String sql =
                    "select * from users where email=? and password=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,email);
            ps.setString(2,password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                User u = new User();

                u.setId(rs.getInt("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));

                return u;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}