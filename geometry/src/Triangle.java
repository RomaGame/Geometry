public class Triangle {
    double sideA;
    double sideB;
    double sideC;
    public Triangle(double sideA, double sideB, double sideC) {
        if (sideA<0 || sideB<0 || sideC<0 || sideA+sideB<sideC || sideB+sideC<sideA || sideA+sideC<sideB){
            throw new RuntimeException("There is no figure with such parameters.");
        } else {
            this.sideA = sideA;
            this.sideB = sideB;
            this.sideC = sideC;
        }
    }
    public double Area(){
        double p = (sideA+sideB+sideC)/2;
        return Math.sqrt(p*(p-sideA)*(p-sideB)*(p-sideC));
    }
    public double Perimeter(){
        return sideA+sideB+sideC;
    }
}
