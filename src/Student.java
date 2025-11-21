import java.sql.*;

public class Student {

    private String id;
    private String name;
    private int age;
    private String grade;
    private String branch;
    private String degree;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public void addusers(String id,String name,int age,String grade,String degree,String branch) throws SQLException {
        String url="jdbc:mysql://localhost:3306/student";
        String username="root";
        String password="Sathish@123";
        String query="insert into users value(?,?,?,?,?,?)";
        Connection connection= DriverManager.getConnection(url,username,password);
        PreparedStatement statement=connection.prepareCall(query);
        statement.setString(1,id);
        statement.setString(2,name);
        statement.setInt(3,age);
        statement.setString(4,grade);
        statement.setString(5,degree);
        statement.setString(6,branch);

        int result=statement.executeUpdate();

        if (result>0)
            System.out.println("New student added!");
        else
            System.out.println("Try again");

    }

}
