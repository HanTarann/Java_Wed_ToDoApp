package ra.edu.todoapp.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {
    @GetMapping("/")
    public String welcome() {
        return "welcome";
    }

    @PostMapping("/start")
    public String start(@RequestParam String name, HttpSession session, RedirectAttributes ra) {
        if (name == null || name.trim().isEmpty()) {
            ra.addFlashAttribute("error", "Tên không được để trống!");
            return "redirect:/";
        }

        session.setAttribute("ownerName", name);
        return "redirect:/todos";
    }
}