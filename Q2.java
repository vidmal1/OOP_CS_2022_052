import java.util.*;

public class Q2 {
    public static void main(String[] args) {

    Scanner scanner1 = new Scanner(System.in);
    String fName;
    System.out.print("Enter your first Name :");
    fName = scanner1.next();

    Scanner scanner2 = new Scanner(System.in);
    String mName;
    System.out.print("Enter your middle Name :");
    mName = scanner2.next();


    Scanner scanner3 = new Scanner(System.in);
    String lName;
    System.out.print("Enter your last Name :");
    lName = scanner3.next();

    // output part 

    System.out.print(lName +","+ " "+ fName + " "+mName.charAt(0)+".");
    

  }
}




