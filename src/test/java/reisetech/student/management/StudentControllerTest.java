package reisetech.student.management;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class StudentControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void getStudentが取得できること() throws Exception {

        mockMvc.perform(get("/student/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("山田太郎"))
                .andExpect(jsonPath("$.kanaName").value("ヤマダタロウ"))
                .andExpect(jsonPath("$.nickname").value("タロ"))
                .andExpect(jsonPath("$.email").value("taro@example.com"))
                .andExpect(jsonPath("$.area").value("東京"))
                .andExpect(jsonPath("$.age").value(25))
                .andExpect(jsonPath("$.sex").value("男性"));
    }
}