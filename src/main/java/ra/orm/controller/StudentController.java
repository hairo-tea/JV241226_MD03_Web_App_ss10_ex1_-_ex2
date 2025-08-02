package ra.orm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.orm.dto.StudentDTO;
import ra.orm.entity.Student;
import ra.orm.service.IStudentService;

import javax.validation.Valid;


@Controller
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private IStudentService studentService;

    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "studentList";
    }

    @GetMapping("/add")
    public String showAddStudentForm(Model model) {
        model.addAttribute("student", new StudentDTO());
        return "addStudent";
    }

    @PostMapping("/add")
    public String addStudent(@Valid
                             @ModelAttribute("student") StudentDTO studentDTO,
                             BindingResult bindingResult,
                             RedirectAttributes redirectAttributes,
                             Model model) {
        if (bindingResult.hasErrors()) {
            System.out.println(">>> Có lỗi validate: " + bindingResult.getAllErrors());
            model.addAttribute("student", studentDTO);
            return "addStudent";
        }
        try {
            studentService.saveStudent(studentDTO);
            redirectAttributes.addFlashAttribute("message", "Student added successfully");
            return "redirect:/students";
        }catch (Exception e) {
            System.out.println(">>> Lỗi khi lưu student: " + e.getMessage());
            model.addAttribute("student", studentDTO);
            return "addStudent";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditStudentForm(@PathVariable Long id, Model model) {
       Student student = studentService.getStudentById(id);
       model.addAttribute("student", student);
        return "editStudents";
    }
    @PostMapping("/edit/{id}")
    public String editStudent(@Valid @ModelAttribute("student") StudentDTO studentDTO,
                              @PathVariable("id") Long id,
                              BindingResult bindingResult, RedirectAttributes redirectAttributes, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("student", studentDTO);
            return "editStudents";
        }
        studentService.updateStudent(id, studentDTO);
        redirectAttributes.addFlashAttribute("message", "Student edited successfully");
        return "redirect:/students";
    }
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        studentService.deleteStudent(id);
        redirectAttributes.addFlashAttribute("message", "Student deleted successfully");
        return "redirect:/students";
    }

}
