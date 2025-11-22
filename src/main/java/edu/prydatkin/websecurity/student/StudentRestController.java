package edu.prydatkin.websecurity.student;

/*
    @author lilbl
    @project webSecurity
    @class ItemRestController
    @version 1.0.0
    @since 10/2/2025 - 23.46
*/

import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@AllArgsConstructor
public class StudentRestController {

    private final StudentService service;

    @GetMapping
    public List<Student> getItems() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Student getOneItem(@PathVariable String id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }

    @PostMapping
    public Student create(@RequestBody Student student) {
        return service.create(student);
    }

    @PutMapping
    public Student update(@RequestBody Student student) {
        return service.update(student);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/hello/admin")
    public String helloAdmin() { return "Hello Admin!"; }

    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/hello/student")
    public String helloStudent() {
        return "Hello Student!";
    }

    @PreAuthorize("hasRole('TEACHER')")
    @GetMapping("/hello/teacher")
    public String helloTeacher() {
        return "Hello Teacher!";
    }

    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    @GetMapping("/gender/{gender}")
    public List<Student> getByGender(@PathVariable String gender) {
        return service.getByGender(gender);
    }

    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    @GetMapping("/time")
    public String getServerTime() {
        return java.time.LocalDateTime.now().toString();
    }

    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    @GetMapping("/count/gender/{gender}")
    public long countByGender(@PathVariable String gender) {
        return service.countByGender(gender);
    }

    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    @GetMapping("/names")
    public List<String> getAllNames() {
        return service.getAllNames();
    }

    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    @GetMapping("/sorted")
    public List<Student> getAllSortedByName() {
        return service.getAllSortedByName();
    }
}

