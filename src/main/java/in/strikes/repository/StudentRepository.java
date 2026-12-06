package in.strikes.repository;

import in.strikes.model.Student;

import javax.swing.*;
import java.beans.PropertyEditorSupport;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {

        String url = "jdbc:mysql://localhost:3306/jdbc_demo";
        String username = "Enter ur username";
        String password = "Enter ur password";



        public void createStudent(Student student){

            String sql = """
                                INSERT INTO students(name,email,age)
                                VALUES(?,?,?)
                                
                                """;

                try(    Connection connection = DriverManager.getConnection(url, username, password);
                        PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ) {

               preparedStatement.setString(1, student.getName());
               preparedStatement.setString(2, student.getEmail());
               preparedStatement.setInt(3, student.getAge());




               int rowAffected = preparedStatement.executeUpdate();
               if (rowAffected == 1){
                   System.out.println("Creat Operation Successfully");
               }else {
                   System.out.println("Creation Failed");
               }



            } catch (SQLException e) {
                System.out.println("DataBase Connection Failed");
                e.printStackTrace();
            }

        }

        public void updateStudent(Student student, Long id){
            String sql = """
                            UPDATE students
                            SET name = ?,
                                email = ?,
                                age = ?
                                WHERE id = ?
                            """;

            try( Connection connection = DriverManager.getConnection(url, username, password);

                 PreparedStatement preparedStatement = connection.prepareStatement(sql);
                 ) {

                preparedStatement.setString(1, student.getName());
                preparedStatement.setString(2, student.getEmail());
                preparedStatement.setInt(3, student.getAge());
                preparedStatement.setLong(4, id);


                int rowAffected = preparedStatement.executeUpdate();
                if (rowAffected == 1){
                    System.out.println("Update Operation Successfully");
                }else {
                    System.out.println("Updation Failed");
                }


            } catch (SQLException e) {
                System.out.println("DataBase Connection Failed");
                e.printStackTrace();
            }
        }

        public void deleteStudent(Long id){
            String sql = """
                            DELETE from students WHERE id = ?   
                            """;
            try (Connection connection = DriverManager.getConnection(url, username, password);

                 PreparedStatement preparedStatement = connection.prepareStatement(sql);
                 ){

                preparedStatement.setLong(1,id);

                int rowAffected = preparedStatement.executeUpdate();
                if (rowAffected  == 1){
                    System.out.println("Delete Operation Successfully");
                }else {
                    System.out.println("Deletion Failed");
                }


            } catch (SQLException e) {
                System.out.println("DataBase Connection Failed");
                e.printStackTrace();
            }
        }

        public void getStudentById(Long id){
            String sql = """
                          SELECT name , email, age , id FROM students
                          WHERE id = ?
                          """;


            try( Connection connection = DriverManager.getConnection(url, username, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(sql);
                 ) {

                preparedStatement.setLong(1,id);
                try ( ResultSet resultSet = preparedStatement.executeQuery();){

                    if (resultSet.next()){

                    Student student =  mapRow(resultSet);
                    System.out.println(student);
                    }
                }


            } catch (SQLException e) {
                System.out.println("DataBase Connection Failed");
                e.printStackTrace();
            }
        }

    public void getStudent(){
        String sql = """
                          SELECT name , email, age , id FROM students
                          """;


        try( Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ) {
            try ( ResultSet resultSet = preparedStatement.executeQuery();){
                List<Student> studentList = new ArrayList<>();
                while (resultSet.next()){
                    Student student =  mapRow(resultSet);
                    studentList.add(student);
                    System.out.println(student);
                }
            }


        } catch (SQLException e) {
            System.out.println("DataBase Connection Failed");
            e.printStackTrace();
        }
    }




        public void completeCURD(){
            try {
                Connection connection = DriverManager.getConnection(url, username, password);

                Statement statement = connection.createStatement();

                String sql = "SELECT id, name, email, age" +
                        " FROM students WHERE id = 2";
                boolean result = statement.execute(sql);
                if (result){
                    ResultSet resultSet = statement.getResultSet();
                }
                else {
                    int rowAffected = statement.getUpdateCount();
                }

                connection.close();

            } catch (SQLException e) {
                System.out.println("DataBase Connection Failed");
                e.printStackTrace();
            }
        }
        private Student mapRow(ResultSet resultSet) throws SQLException {
            Student student = new Student();
            student.setId(resultSet.getLong("id"));
            student.setName(resultSet.getString("name"));
            student.setEmail(resultSet.getString("email"));
            student.setAge(resultSet.getInt("age"));

            return student;

        }


}

