package za.ac.tut.model.bl;

import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import za.ac.tut.model.entity.Student;

@Stateless
public class StudentFacade extends AbstractFacade<Student> implements StudentFacadeLocal {

    @PersistenceContext(unitName = "TestManagementWebAppPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public StudentFacade() {
        super(Student.class);
    }

    @Override
    public List<Student> getPassedStudents() {
        String jpql = "SELECT s FROM Student s WHERE s.mark >= 50 ORDER BY s.id";
        Query query = em.createQuery(jpql);
        return query.getResultList();
    }

    @Override
    public List<Student> getFailedStudents() {
        String jpql = "SELECT s FROM Student s WHERE s.mark < 50 ORDER BY s.id";
        Query query = em.createQuery(jpql);
        return query.getResultList();
    }

    @Override
    public Double getPassRate() {
        String jpqlPassed = "SELECT COUNT(s) FROM Student s WHERE s.mark >= 50";
        String jpqlTotal = "SELECT COUNT(s) FROM Student s";

        Long numPassed = (Long) em.createQuery(jpqlPassed).getSingleResult();
        Long numTotal = (Long) em.createQuery(jpqlTotal).getSingleResult();

        if (numTotal == 0) {
            return 0.0;
        }

        return (numPassed * 100.0) / numTotal;
    }

    @Override
    public Double getAvgMark() {
        String jpql = "SELECT AVG(s.mark) FROM Student s";
        Double avgMark = (Double) em.createQuery(jpql).getSingleResult();

        if (avgMark == null) {
            return 0.0;
        }

        return avgMark;
    }

    @Override
    public Student getBestStudent() {
        String jpql = "SELECT s FROM Student s WHERE s.mark = "
                + "(SELECT MAX(st.mark) FROM Student st) ORDER BY s.id";

        Query query = em.createQuery(jpql);
        query.setMaxResults(1);

        List<Student> students = query.getResultList();

        if (students.isEmpty()) {
            return null;
        }

        return students.get(0);
    }

    @Override
    public List<Student> getStudentsWithinMarksRange(Integer minMark, Integer maxMark) {
        String jpql = "SELECT s FROM Student s "
                + "WHERE s.mark >= :minMark AND s.mark <= :maxMark "
                + "ORDER BY s.id";

        Query query = em.createQuery(jpql);
        query.setParameter("minMark", minMark);
        query.setParameter("maxMark", maxMark);

        return query.getResultList();
    }

}
