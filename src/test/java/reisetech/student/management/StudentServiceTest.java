package reisetech.student.management;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import reisetech.student.management.data.Student;

@SpringBootTest
class StudentServiceTest {

    @Autowired
    private StudentService sut;

    @Test
    void 受講生詳細の一覧検索＿全件機能が動作すること() {
        // 実行
        List<Student> actual = sut.findAll();

        // 確認
        assertNotNull(actual);
    }

    @Test
    void 受講生を登録できること() {
        Student student = new Student();
        student.setName("山田太郎");
        student.setKanaName("ヤマダタロウ");
        student.setNickname("ヤマダ");
        student.setEmail("taro@example.com");
        student.setArea("東京");
        student.setAge(20);
        student.setSex("男性");

        // 実行
        sut.registerStudent(student);

        // 確認
        List<Student> students = sut.findAll();

        assertTrue(
                students.stream()
                        .anyMatch(s -> s.getEmail().equals("taro@example.com"))
        );
    }

    @Test
    void 受講生情報を更新できること() {
        // 準備
        Student student = sut.findById(1);

        // 更新
        student.setName("更新テスト");
        sut.updateStudent(student);

        // 確認
        Student actual = sut.findById(1);

        assertEquals("更新テスト", actual.getName());
    }
}