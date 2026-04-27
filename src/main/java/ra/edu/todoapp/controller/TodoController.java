package ra.edu.todoapp.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.edu.todoapp.model.entity.Todo;
import ra.edu.todoapp.repository.TodoRepository;

@Controller
@RequestMapping("/todos")
public class TodoController {

    private final TodoRepository todoRepository;

    public TodoController(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @GetMapping
    public String list(Model model, HttpSession session) {
        String owner = (String) session.getAttribute("ownerName");
        if (owner == null) return "redirect:/";

        model.addAttribute("ownerName", owner);
        model.addAttribute("todos", this.todoRepository.findAll());
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model, HttpSession session) {
        if (session.getAttribute("ownerName") == null) return "redirect:/";

        model.addAttribute("todo", new Todo());
        return "form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model,
                       HttpSession session, RedirectAttributes ra) {

        if (session.getAttribute("ownerName") == null) return "redirect:/";

        Todo todo = this.todoRepository.findById(id).orElse(null);
        if (todo == null) {
            ra.addFlashAttribute("message", "Không tìm thấy!");
            return "redirect:/todos";
        }

        model.addAttribute("todo", todo);
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("todo") Todo todo,
                       BindingResult result,
                       HttpSession session,
                       RedirectAttributes ra) {

        if (session.getAttribute("ownerName") == null) return "redirect:/";

        if (result.hasErrors()) return "form";

        boolean isNew = (todo.getId() == null);
        this.todoRepository.save(todo);

        ra.addFlashAttribute("message",
                isNew ? "Thêm thành công!" : "Cập nhật thành công!");

        return "redirect:/todos";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id,
                         HttpSession session,
                         RedirectAttributes ra) {

        if (session.getAttribute("ownerName") == null) return "redirect:/";

        if (this.todoRepository.existsById(id)) {
            this.todoRepository.deleteById(id);
            ra.addFlashAttribute("message", "Xóa thành công!");
        }

        return "redirect:/todos";
    }
}