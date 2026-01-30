package question2;

/************************************************************
 * Name: Junior Jeremiah
 * Date: 1/30/2026
 * Assignments:
 * Class Number:
 * Description:
 ************************************************************/
public abstract class Shape implements IShape {

    private String shapeType;

    public Shape(String shapeType){
        this.shapeType = shapeType;
    }

    @Override
    public String toString(){
        return shapeType;
    }
}
