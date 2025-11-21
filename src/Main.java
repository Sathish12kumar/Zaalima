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
                searchuser();
                break;
            case 4:
                deleteuser();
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
        System.out.println("Enter Student ID(S0XX): ");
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

    public static void searchuser() throws SQLException {
        System.out.println("Enter below choice");
        System.out.println("1. Search with Student id");
        System.out.println("2. Search with Student name");
        Scanner scanner=new Scanner(System.in);
        int choice=scanner.nextInt();

        Connection connection = DriverManager.getConnection(url, username, password);
        ResultSet set = null;

        switch (choice) {
            case 1:
                System.out.println("Enter student id:");
                scanner.nextLine();
                String id = scanner.nextLine();

                CallableStatement statement1 = connection.prepareCall("{call getstdid(?)}");
                statement1.setString(1, id);
                set = statement1.executeQuery();
                break;

            case 2:
                System.out.println("Enter student name:");
                scanner.nextLine();
                String name = scanner.nextLine();

                CallableStatement statement2 = connection.prepareCall("{call getstdname(?)}");
                statement2.setString(1, name);
                set = statement2.executeQuery();
                break;

            default:
                System.out.println("Invalid choice");
                return;
        }

        if (set != null && set.next()) {
            System.out.print("Id: " + set.getString("id") + ", ");
            System.out.print("name: " + set.getString("stdname") + ", ");
            System.out.print("age: " + set.getInt("age") + ", ");
            System.out.print("grade: " + set.getString("grade") + ", ");
            System.out.print("degree: " + set.getString("degree") + ", ");
            System.out.println("branch: " + set.getString("branch"));
        } else {
            System.out.println("There is no student");
        }

    }

    public static void  deleteuser() throws SQLException {
        Scanner scanner=new Scanner(System.in);
        String id=scanner.nextLine();
        String query="delete from users where id='"+id+"'";
        Connection connection=DriverManager.getConnection(url,username,password);
        Statement statement=connection.createStatement();
        int result=statement.executeUpdate(query);

        if (result>0)
            System.out.println("Deleted successfully!");
        else
            System.out.println("Try again");
    }
}