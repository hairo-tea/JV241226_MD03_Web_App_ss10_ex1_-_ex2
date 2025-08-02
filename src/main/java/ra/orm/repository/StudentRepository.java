package ra.orm.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ra.orm.entity.Student;

import java.util.List;

@Repository
public class StudentRepository {
    @Autowired
    private SessionFactory sessionFactory;

    public List<Student> getStudents() {

        try (Session session = sessionFactory.openSession()){
            return session.createQuery("from Student", Student.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public Student getStudentById(Long id) {

        try (Session session = sessionFactory.openSession()){
            return session.get(Student.class, id);
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }
    public void saveStudent(Student student) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.save(student);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }finally{
            session.close();
        }
    }
    public void updateStudent(Student student) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try{
            session.update(student);
            tx.commit();
        }catch(Exception e){
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }finally{
            session.close();
        }
    }
    public void deleteStudent(Long id) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try{
            Student student = session.get(Student.class, id);
            session.delete(student);
            tx.commit();
        }catch(Exception e){
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }finally{
            session.close();
        }
    }
}
