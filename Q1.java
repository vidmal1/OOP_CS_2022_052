import java.util.Scanner;

public class Q1 {
  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    String oddName;

    System.out.print("Enter the Odd-length word : ");

    oddName = scanner.next();

    if (oddName.length() % 2 == 0) {

      System.out.println("You Enter the Even-length word.");

    } else {

      System.out.println("Middle character is :" + oddName.charAt(oddName.length() / 2));
    }

  }
}
