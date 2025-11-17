package com.javaspring.cruddemo;

import com.javaspring.cruddemo.DAO.studentDAO;
import com.javaspring.cruddemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

    @Bean
    public CommandLineRunner commandLineRunner(studentDAO studentDAO){
        return runner ->{
            //createStudent(studentDAO);
            //readStudent(studentDAO);
            //queryForStudent(studentDAO);
            //queryForStudentByLastName(studentDAO);
            //updateStudent(studentDAO);
            //deleteStudent(studentDAO);
            //deleteAllStudent(studentDAO);
        };
    }

    private void deleteAllStudent(studentDAO studentDAO) {
        int deleted = studentDAO.dalateAll();
        System.out.println("number of rows deleted: "+ deleted);
    }

    private void deleteStudent(studentDAO studentDAO) {
        studentDAO.delete(8);
    }

    private void updateStudent(studentDAO studentDAO) {
        //find the student by id
        int studentId = 2;
        Student mystudent = studentDAO.findById(studentId);

        //change the first name
        mystudent.setFirstName("Hossam");
        //update
        studentDAO.update(mystudent);
        //show the change
        System.out.println(mystudent);
    }

    private void queryForStudentByLastName(studentDAO studentDAO) {
        List<Student> students = studentDAO.findByLastName("ali");
        for (Student thestudent:students){
            System.out.println(thestudent);
        }
    }

    private void queryForStudent(studentDAO studentDAO) {
        List<Student> theStudents=studentDAO.findAll();
        for(Student student:theStudents){
            System.out.println(student);
        }
    }

    private void readStudent(studentDAO studentDAO) {
        //create a student object
        System.out.println("creating the student.....");
        Student newStudent = new Student("katy","nasr","katy@gmail.com");

        // save the student
        System.out.println("Saving data......");
        studentDAO.save(newStudent);

        //display id of saved student
        System.out.println("saved..."+newStudent.getId());
        //display student
        System.out.println(studentDAO.findById(newStudent.getId()));

    }

    private void createStudent(studentDAO studentDAO) {
        System.out.println("Creating New Student......");
        Student newStudent = new Student("David","Emad","david@gmail.com");
        Student newStudent2 = new Student("Ahmed","Ali","Ali@gmail.com");
        Student newStudent3 = new Student("Viv","Nagy","Viv@gmail.com");
        Student newStudent4 = new Student("kim","ibra","kim@gmail.com");

        System.out.println("Saving The Student To DataBase......");
        studentDAO.save(newStudent2);
        studentDAO.save(newStudent3);
        studentDAO.save(newStudent4);

        System.out.println("Saved....:"+ newStudent.getId());
    }
}
