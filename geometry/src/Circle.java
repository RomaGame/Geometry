public class Circle {
    double radius;
    public Circle(double radius) {
        if (radius<0){
            throw new RuntimeException("There is no figure with such parameters.");
        } else {
            this.radius = radius;
        }
    }
    public double Area(){
        return Math.PI*radius*radius;
    }
    public double Perimeter() {
        return Math.PI * radius * 2;
    }
}
