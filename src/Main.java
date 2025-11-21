import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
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
                break;
            case 2:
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
}