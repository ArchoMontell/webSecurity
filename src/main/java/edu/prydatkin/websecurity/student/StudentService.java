package edu.prydatkin.websecurity.student;

/*
    @author lilbl
    @project webSecurity
    @class ItemService
    @version 1.0.0
    @since 10/2/2025 - 23.44
*/

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@AllArgsConstructor
public class StudentService {

    private final StudentRepository repository;

    private List<Student> students;

    @PostConstruct
    void init() {
        students.add(new Student("1", "Vasya", "Male"));
        students.add(new Student("2", "Olena", "Female"));
        students.add(new Student("3", "Maksym", "Male"));
        repository.saveAll(students);
    }

    public List<Student> getAll() {
        return repository.findAll();
    }

    public Student getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }

    public Student create(Student student) {
        return repository.save(student);
    }

    public Student update(Student student) {
        return repository.save(student);
    }

    public List<Student> getByGender(String gender) {
        return repository.findByGender(gender);
    }

    public long countByGender(String gender) {
        return repository.countByGender(gender);
    }

    public List<String> getAllNames() {
        return repository.findAll().stream()
                .map(Student::getName)
                .toList();
    }

    public List<Student> getAllSortedByName() {
        return repository.findAll().stream()
                .sorted(Comparator.comparing(Student::getName))
                .toList();
    }
}
