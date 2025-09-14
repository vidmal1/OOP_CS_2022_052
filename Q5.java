import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter outer radius of the circle : ");
        int ro = scanner.nextInt();

        System.out.print("Enter inner radius of the circle : ");
        int ri = scanner.nextInt();

        Circle outerCircle = new Circle(ro);
        Circle innerCircle = new Circle(ri);


        double shadedArea = outerCircle.computeArea() - innerCircle.computeArea();
        double outerCirc = outerCircle.computeCircumference();
        double innerCirc = innerCircle.computeCircumference();

        System.out.println("Shaded area : "+shadedArea);
        System.out.printf("Circumference of outer circle : %.2f\n",outerCirc);
        System.out.printf("Circumference of inner circle : %.2f\n",innerCirc);
    }


}