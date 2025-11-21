import java.sql.*;
import java.util.Scanner;

public class Main {
    private static final String url="jdbc:mysql://localhost:3306/student";
    private static final String username="root";
    private static final String password="Sathish@123";

    public static void main(String[] args) throws SQLException {
        System.out.println("Welcome to Student management system");
        System.out.println("1. Add student");
        System.out.println("2. View all student");
        System.out.println("3. Search student");
        System.out.println("4. Delete student");
        System.out.println("5. Exit");

        Scanner scanner=new Scanner(System.in);
        int option=scanner.nextInt();
        System.out.println("Entered:"+option);

        switch (option){
            case 1:
                addStudent();
                break;
            case 2:
                getuser();
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                System.out.println("Program executed!");
                break;
            default:
                System.out.println("Enter your choice properly");
                break;
        }
    }

    public static void getuser() throws SQLException {
        String query="select * from users";
        Connection connection= DriverManager.getConnection(url,username,password);
        Statement statement=connection.createStatement();
        ResultSet set=statement.executeQuery(query);

        while (set.next()){
            System.out.print("userId: "+set.getString(1)+", ");
            System.out.print("Name: "+set.getString(2)+", ");
            System.out.print("Age: "+set.getInt(3)+", ");
            System.out.print("Grade: "+set.getString(4)+", ");
            System.out.print("Degree: "+set.getString(5)+", ");
            System.out.print("Branch: "+set.getString(6));
            System.out.println("\n ----- ----- \n");
        }
    }

    public static void addStudent() throws SQLException {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter Student ID: ");
        String ids=scanner.nextLine();
        System.out.println("Enter student name: ");
        String name=scanner.nextLine();
        System.out.println("Enter student age: ");
        int age=scanner.nextInt();
        System.out.println("Enter student grade: ");
        scanner.nextLine();
        String grade=scanner.nextLine();
        System.out.println("Enter student degree: ");
        String degree=scanner.nextLine();
        System.out.println("Enter student branch: ");
        String branch=scanner.nextLine();

        Student student=new Student();
        student.addusers(ids,name,age,grade.toUpperCase(),degree.toUpperCase(),branch);

        System.out.println("code executed");
    }
}