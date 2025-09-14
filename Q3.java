import java.util.*;

public class Q3 {

  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    float centimeter;

    System.out.print("Enter the Centimeter Value : ");

    centimeter = scanner.nextFloat();

    int Nofeet;
    int Noinches, ReNoinches;

    Noinches = (int) (centimeter / 2.54);

    Nofeet = (Noinches / 12);

    ReNoinches = (Noinches % 12);

    System.out.println("Number of feet and inches are : " + Nofeet + "  ,  " + ReNoinches);

  }
}
