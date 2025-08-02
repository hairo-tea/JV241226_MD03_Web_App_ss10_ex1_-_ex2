package ra.orm.service;

import ra.orm.dto.StudentDTO;
import ra.orm.entity.Student;

import java.util.List;

public interface IStudentService {
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    void saveStudent(StudentDTO studentDTO);
    void updateStudent(Long id, StudentDTO studentDTO);
    void deleteStudent(Long id);
}
