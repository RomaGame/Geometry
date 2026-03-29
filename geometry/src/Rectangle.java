public class Rectangle {
    double length;
    double width;
    public Rectangle(double length, double width) {
        if (length<0 || width<0){
            throw new RuntimeException("There is no figure with such parameters.");
        } else {
            this.length = length;
            this.width = width;
        }
    }
    public double Area(){
        return length*width;
    }
    public double Perimeter(){
        return 2*(length+width);
    }
}
