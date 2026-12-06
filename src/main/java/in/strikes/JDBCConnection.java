
package in.strikes;

import in.strikes.model.Student;
import in.strikes.repository.StudentRepository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConnection {
    public static void main(String[] args) {
        StudentRepository studentRepository = new StudentRepository();

//        studentRepository.createStudent(new Student("Rohan","rohan@gmail.com",21));

//    studentRepository.updateStudent(new Student("Rohan Negi","rohan@gmail.com",  26),4L);

//        studentRepository.deleteStudent(4L);

//       studentRepository.getStudentById(2L);
        studentRepository.getStudent();

    }
}
