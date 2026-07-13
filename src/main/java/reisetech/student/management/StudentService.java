package reisetech.student.management;

import org.springframework.stereotype.Service;
import java.util.List;
import reisetech.student.management.data.Student;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Student findById(Integer id) {
        return studentRepository.findById(id);
    }

    public void updateStudent(Student student) {
        studentRepository.updateStudent(student);
    }
    public void registerStudent(Student student) {
        studentRepository.registerStudent(student);
    }
}