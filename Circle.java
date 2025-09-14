public class Circle {
    
    int radius;

    Circle(int r){
        radius = r;
    }

    public double computeArea(){
        double area = radius * radius * 3.14;
        return area;
    }

    public double computeCircumference(){
        double circ = 2 * 3.14 * radius;
        return circ;
    }
}