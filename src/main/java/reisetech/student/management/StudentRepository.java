package reisetech.student.management;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Insert;

import java.util.List;

import reisetech.student.management.data.Student;

@Mapper
public interface StudentRepository {

    @Select("""
        SELECT *
        FROM student
    """)
    List<Student> findAll();

    @Select("""
        SELECT *
        FROM student
        WHERE id = #{id}
    """)
    Student findById(Integer id);

    @Insert("""
    INSERT INTO student
    (name, kana_name, nickname, email, area, age, sex)
    VALUES
    (#{name}, #{kanaName}, #{nickname},
     #{email}, #{area}, #{age}, #{sex})
""")
    void registerStudent(Student student);

    @Update("""
        UPDATE student
        SET
            name = #{name},
            kana_name = #{kanaName},
            nickname = #{nickname},
            email = #{email},
            area = #{area},
            age = #{age},
             sex = #{sex}
        WHERE id = #{id}
    """)
    void updateStudent(Student student);
}
