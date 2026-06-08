package com.dao;

import java.sql.*;
import java.util.ArrayList;

import com.db.DBConnection;
import com.model.Product;

public class ProductDAO {

    Connection con = DBConnection.getConnection();

    public ArrayList<Product> getAllProducts() {

        ArrayList<Product> list =
                new ArrayList<>();

        try {

            PreparedStatement ps =
                    con.prepareStatement(
                            "select * from products");

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Product p = new Product();

                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setPrice(rs.getDouble("price"));

                list.add(p);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}