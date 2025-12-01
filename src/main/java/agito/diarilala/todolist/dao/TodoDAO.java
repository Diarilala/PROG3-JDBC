package agito.diarilala.todolist.dao;

import agito.diarilala.todolist.entity.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.List;
import java.util.Objects;


@Repository
public class TodoDAO {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public TodoDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    //toutes les requetes SQL
    public Todo insert(Todo todo){
        String sql = "INSERT INTO todos(title, description, completed, deadline) VALUES (?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, new String[]{"id"});
            ps.setString(1, todo.getTitle());
            ps.setString(2, todo.getDescription());
            ps.setBoolean(3, todo.isCompleted());
            if (todo.getDeadline() != null) {
                ps.setTimestamp(4, Timestamp.from(todo.getDeadline()));
            } else {
                ps.setNull(4, Types.TIMESTAMP);
            }
            return ps;
        }, keyHolder);

        todo.setId(Objects.requireNonNull(keyHolder.getKey()).intValue());
        return todo;
    }
//    public List<Todo> findAll() {
//        String sql = "SELECT * FROM todos GROUP BY completed, id";
//        return jdbcTemplate.query(sql, rowMapper);
//    }
//
//    public Todo findById(int id) {
//        String sql = "SELECT * FROM todos WHERE id = ?";
//        return jdbcTemplate.queryForObject(sql, rowMapper, id);
//    }
//
//    public Todo delete(int id) {
//        String sql = "DELETE FROM todos WHERE id = ?";
//        jdbcTemplate.update(sql, id);
//        return null;
//    }
}
