package reisetech.student.management;

import org.springframework.stereotype.Service;

@Service
public class TriangleService {

    public String judge(int side1, int side2, int side3) {

        // 三角形にならない場合
        if (side1 + side2 <= side3 ||
                side1 + side3 <= side2 ||
                side2 + side3 <= side1) {
            return "三角形ではありません";
        }

        // 正三角形
        if (side1 == side2 && side2 == side3) {
            return "正三角形です";
        }

        // 二等辺三角形
        if (side1 == side2 ||
                side1 == side3 ||
                side2 == side3) {
            return "二等辺三角形です";
        }

        // 不等辺三角形
        return "不等辺三角形です";
    }
}