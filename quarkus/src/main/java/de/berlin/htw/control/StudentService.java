package de.berlin.htw.control;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import de.berlin.htw.boundary.dto.StudentRecord;

@ApplicationScoped
public class StudentService {

    @Inject
    DataSource dataSource;

    public List<StudentRecord> getAllStudents() {
        final List<StudentRecord> students = new ArrayList<>();
        final String sql = "SELECT id, matrikelnummer, name FROM students ORDER BY id";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                students.add(new StudentRecord(
                    resultSet.getLong("id"),
                    resultSet.getString("matrikelnummer"),
                    resultSet.getString("name")));
            }
            return students;
        } catch (Exception e) {
            throw new IllegalStateException("Failed to load students from database", e);
        }
    }
}
