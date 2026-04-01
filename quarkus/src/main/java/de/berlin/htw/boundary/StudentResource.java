package de.berlin.htw.boundary;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import de.berlin.htw.boundary.dto.StudentRecord;
import de.berlin.htw.control.StudentService;

@Path("/students")
public class StudentResource {

    @Inject
    StudentService service;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<StudentRecord> getAll() {
        return service.getAllStudents();
    }
}
