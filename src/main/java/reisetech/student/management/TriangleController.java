package reisetech.student.management;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TriangleController {

    @GetMapping("/triangle")
    public String showTrianglePage() {
        return "triangle";
    }

    @PostMapping("/triangle/judge")
    public String judgeTriangle(
            @RequestParam int side1,
            @RequestParam int side2,
            @RequestParam int side3,
            Model model) {

        String result = triangleService.judge(side1, side2, side3);

        model.addAttribute("side1", side1);
        model.addAttribute("side2", side2);
        model.addAttribute("side3", side3);
        model.addAttribute("result", result);

        return "triangle";
    }

    private final TriangleService triangleService;

    public TriangleController(TriangleService triangleService) {
        this.triangleService = triangleService;
    }
}