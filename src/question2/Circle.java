package question2;

import static java.lang.Math.pow;

/************************************************************
 * Name: Junior Jeremiah
 * Date: 1/30/2026
 * Assignments:
 * Class Number:
 * Description:
 ************************************************************/
public class Circle extends Shape{

    private final double r;

    public Circle(double r){
        super("Circle");
        this.r = r;
    }

    public double area(){
        return Math.PI * pow(r,2);
    }

    public double perimeter(){
        return 2 * Math.PI * r;
    }
}
