package com.javaspring.cruddemo.DAO;

import com.javaspring.cruddemo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentDAOImp implements studentDAO{
    //Define field for entity manager
    private EntityManager entityManager;

    //inject entity manager using constructor injection
    public StudentDAOImp(EntityManager entityManager){
        this.entityManager=entityManager;
    }

    //implement save method
    @Override
    @Transactional
    public void save(Student thestudent) {
        entityManager.persist(thestudent);
    }

    @Override
    public Student findById(Integer id) {
        return entityManager.find(Student.class , id);
    }

    @Override
    public List<Student> findAll() {
        TypedQuery<Student> theQuery = entityManager.createQuery("FROM Student order by firstName" , Student.class);
        return theQuery.getResultList();
    }

    @Override
    public List<Student> findByLastName(String lastName) {
        TypedQuery<Student> theQuery = entityManager.createQuery("FROM Student WHERE lastName=:Data" , Student.class);
        theQuery.setParameter("Data",lastName);
        return theQuery.getResultList();
    }

    @Override
    @Transactional
    public void update(Student thestudent) {
        entityManager.merge(thestudent);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        Student mystudent = entityManager.find(Student.class , id);
        entityManager.remove(mystudent);
    }

    @Override
    @Transactional
    public int dalateAll() {
        int numOfDeletedRows = entityManager.createQuery("DELETE FROM Student").executeUpdate();
        return numOfDeletedRows;
    }


}
