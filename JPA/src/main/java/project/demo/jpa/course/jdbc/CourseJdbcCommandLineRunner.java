package project.demo.jpa.course.jdbc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CourseJdbcCommandLineRunner implements CommandLineRunner {
//    @Autowired
//    private CourseJdbcRepository courseJdbcRepository;
//
//

    @Autowired
    private CourseSpringDataJpaRepository courseSpringDataJpaRepository;

    @Override
    public void run(String... args) throws Exception {
//        courseJdbcRepository.insert(new Course(1,"Learn AWS","jose "));
//        courseJdbcRepository.insert(new Course(2,"Learn Azure","jose "));
//        courseJdbcRepository.insert(new Course(3,"Learn Devops","jose "));
//
//        courseJdbcRepository.insert(new Course(4,"Learn Java","jose "));
//        courseJdbcRepository.deleteById((long) 1);
//        System.out.println(courseJdbcRepository.findById(2));
//        System.out.println(courseJdbcRepository.findById(3));
//        System.out.println(courseJdbcRepository.findById(4));
        courseSpringDataJpaRepository.save(new Course(1, "Learn AWS", "jose "));
        courseSpringDataJpaRepository.save(new Course(2, "Learn Azure", "jose "));
        courseSpringDataJpaRepository.save(new Course(3, "Learn Devops", "jose "));

        courseSpringDataJpaRepository.save(new Course(4, "Learn Java", "jose "));
        courseSpringDataJpaRepository.deleteById((long) 1);
        System.out.println(courseSpringDataJpaRepository.findAll());


    }
}
