package project.demo.jpa.course.jdbc;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public class CourseJpaRepository {
    @PersistenceContext
    private EntityManager em;

    public void insert(Course course){
        em.merge(course);
    }
    public Course findById(int id){
        return em.find(Course.class, id);
    }

    public void deleteById(int id){
        Course course = em.find(Course.class, id);
        em.remove(course);
    }
}
