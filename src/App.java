import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = input.nextLine();

        System.out.println("Enter your age: ");
        int age = input.nextInt();

        System.out.print("Enter your GPA: ");
        double gpa = input.nextDouble();

        Scanner.nextLine();


        System.out.println("Your name: " + name);
        System.out.println("Your age: " + age);
        System.out.println("Your GPA: " + gpa);

        String nickname = null;
        if (nickname == null) {
            System.out.println("Nickname is null.");

        Scanner.close();
        }


    }
}
