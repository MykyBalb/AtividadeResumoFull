package com.simulado.saep.controller;

import com.simulado.saep.model.Student;
import com.simulado.saep.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/school")
public class StudentController {
    //Ia para pegar o uso mais fácil do @Autowired
    @Autowired
    private StudentRepository studentRepository;

    //sites de apoio para verbos http: rocketseat.com.br & treinaweb.com.br
    @PostMapping
    public Student create(@RequestBody Student s) {
        return studentRepository.save(s);
    }

    @GetMapping
    public List<Student> findAllStudents() {
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    public Student findById(@PathVariable Long id) {
        //var serve para criação de variaveis locais
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student details) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        student.setName(details.getName());
        student.setAge(details.getAge());
        student.setEmail(details.getEmail());
        student.setRegistered(details.isRegistered());

        return studentRepository.save(student);
    }

    @DeleteMapping("/{id}")
    public void killProduct(@PathVariable Long id) {
        studentRepository.deleteById(id);
    }
}
