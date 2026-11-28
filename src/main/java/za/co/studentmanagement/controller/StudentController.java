package za.co.studentmanagement.controller;

import jakarta.validation.Valid;
import za.co.studentmanagement.model.Student;
import za.co.studentmanagement.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class StudentController {
    private static final String DUPLICATE_EMAIL_MESSAGE =
            "A student with this email address already exists.";
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }

    @GetMapping("/")
    public String dashboard(@RequestParam(required = false) String search, Model model) {
        model.addAttribute("students", service.findAll(search));
        model.addAttribute("search", search == null ? "" : search);
        model.addAttribute("totalStudents", service.countAll());
        model.addAttribute("activeStudents", service.countActive());
        return "students/list";
    }

    @GetMapping("/students/new")
    public String createForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("pageTitle", "Add student");
        return "students/form";
    }

    @PostMapping("/students")
    public String create(@Valid @ModelAttribute Student student, BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) { model.addAttribute("pageTitle", "Add student"); return "students/form"; }
        try { service.save(student); }
        catch (IllegalStateException ex) { result.rejectValue("email", "duplicate", DUPLICATE_EMAIL_MESSAGE); model.addAttribute("pageTitle", "Add student"); return "students/form"; }
        redirect.addFlashAttribute("success", "Student added successfully.");
        return "redirect:/";
    }

    @GetMapping("/students/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("student", service.findById(id));
        model.addAttribute("pageTitle", "Edit student");
        return "students/form";
    }

    @PostMapping("/students/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute Student student, BindingResult result, Model model, RedirectAttributes redirect) {
        student.setId(id);
        if (result.hasErrors()) { model.addAttribute("pageTitle", "Edit student"); return "students/form"; }
        try { service.save(student); }
        catch (IllegalStateException ex) { result.rejectValue("email", "duplicate", DUPLICATE_EMAIL_MESSAGE); model.addAttribute("pageTitle", "Edit student"); return "students/form"; }
        redirect.addFlashAttribute("success", "Student details updated successfully.");
        return "redirect:/";
    }

    @PostMapping("/students/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        service.delete(id);
        redirect.addFlashAttribute("success", "Student deleted successfully.");
        return "redirect:/";
    }
}
