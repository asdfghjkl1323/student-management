package reisetech.student.management;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import reisetech.student.management.data.Student;

import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.beans.factory.annotation.Autowired;
import reisetech.student.management.StudentRepository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

import reisetech.student.management.data.Student;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @Operation(summary = "一覧検索", description = "受講生の一覧を検索します。")
    @GetMapping("/studentList")
    @ResponseBody
    public List<Student> studentList() {
        return studentService.findAll();
    }

    @Operation(summary = "受講生詳細取得", description = "IDで受講生を取得します。")
    @GetMapping("/student/{id}")
    @ResponseBody
    public Student getStudent(@PathVariable Integer id) {
        return studentService.findById(id);
    }

    // 一覧画面
    @GetMapping("/students")
    public String getStudents(Model model) {

        List<Student> students = studentService.findAll();

        model.addAttribute("students", students);

        return "student";
    }

    // 編集画面
    @GetMapping("/updateStudents")
    public String updateStudents(
            @RequestParam Integer id,
            Model model) {

        Student student = studentService.findById(id);

        model.addAttribute("student", student);

        return "updateStudents";
    }
    @Operation(summary = "受講生登録", description = "受講生を登録します。")
    @PutMapping("/updateStudent")
    @ResponseBody
    public String updateStudent(
            @RequestBody Student student) {

        studentService.updateStudent(student);

        return "更新完了";
    }
    @PostMapping("/registerStudent")
    @ResponseBody
    public String registerStudent(
            @RequestBody Student student) {

        studentService.registerStudent(student);

        return "登録完了";
    }
}