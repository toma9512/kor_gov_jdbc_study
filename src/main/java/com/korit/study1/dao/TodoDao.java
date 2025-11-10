package com.korit.study1.dao;

import com.korit.study1.entity.Todo;
import com.korit.study1.util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TodoDao {
    private static TodoDao instance;

    private TodoDao() {}

    public static TodoDao getInstance() {
        if (instance == null) {
            instance = new TodoDao();
        }
        return instance;
    }

    // username으로 todoList 조회
    public List<Todo> getTodoListByUsername(String username) {
        String sql = "select todo_id, content, username, create_dt, update_dt from todo_tb where username = ?";
        List<Todo> todoList = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    todoList.add(toTodo(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return todoList;
    }

    // content 추가
    public int addContent(Todo todo) {
        String sql = "insert into todo_tb (todo_id, content, username, create_dt) values (0, ?, ?, now())";

        try (Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, todo.getContent());
            ps.setString(2, todo.getUsername());

            int updateInt = ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    todo.setTodoId(id);
                }
            }
            return updateInt;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    private Todo toTodo(ResultSet rs) throws SQLException {
        return Todo.builder()
                .todoId(rs.getInt("todo_id"))
                .content(rs.getString("content"))
                .username(rs.getString("username"))
                .createDt(rs.getTimestamp("create_dt").toLocalDateTime())
                .build();
    }
}
