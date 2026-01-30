package question2;

/************************************************************
 * Name: Junior Jeremiah
 * Date: 1/30/2026
 * Assignments:
 * Class Number:
 * Description:
 ************************************************************/
public class Triangle extends Shape{

    private double base;
    private double height;
    private double side1;
    private double side2;
    private double side3;


    public Triangle(double base, double height){
        super("Triangle");
        this.base =base;
        this.height = height;
    }

    @Override
    public double area(){
        return 0.5 * base * height;
    }

    @Override
    public double perimeter(){
        return side1 + side2 + side3;
    }

}
