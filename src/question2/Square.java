package question2;

/************************************************************
 * Name: Junior Jeremiah
 * Date: 1/30/2026
 * Assignments:
 * Class Number:
 * Description:
 ************************************************************/
public class Square extends Rectangle{

    private double side;

    public Square(double side){
        super(side, side);
        this.side = side;
    }

    public double area(){
        return side * side;
    }

    public double perimeter(){
        return 4 * side;
    }
}
