package za.ac.tut.model.bl;

import java.util.List;
import javax.ejb.Local;
import za.ac.tut.model.entity.Student;

@Local
public interface StudentFacadeLocal {

    void create(Student student);

    void edit(Student student);

    void remove(Student student);

    Student find(Object id);

    List<Student> findAll();

    int count();

    List<Student> getPassedStudents();

    List<Student> getFailedStudents();

    Double getPassRate();

    Double getAvgMark();

    Student getBestStudent();

    List<Student> getStudentsWithinMarksRange(Integer minMark, Integer maxMark);
}