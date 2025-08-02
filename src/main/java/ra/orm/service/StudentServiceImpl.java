package ra.orm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.orm.dto.StudentDTO;
import ra.orm.entity.Student;
import ra.orm.repository.StudentRepository;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements IStudentService {
    @Autowired
    private StudentRepository studentRepository;

    public Student convertStudentDTOToStudent(StudentDTO studentDTO) {
        return Student.builder()
                .studentName(studentDTO.getStudentName())
                .email(studentDTO.getEmail())
                .ageMark(studentDTO.getAgeMark())
                .isStudying(studentDTO.getIsStudying())
                .build();
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.getStudents();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.getStudentById(id);
    }

    @Override
    public void saveStudent(StudentDTO studentDTO) {
        Student student = convertStudentDTOToStudent(studentDTO);
        studentRepository.saveStudent(student);

    }

    @Override
    public void updateStudent(Long id, StudentDTO studentDTO) {
        Student student = convertStudentDTOToStudent(studentDTO);
        student.setId(id);
        studentRepository.updateStudent(student);

    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteStudent(id);
    }
}
