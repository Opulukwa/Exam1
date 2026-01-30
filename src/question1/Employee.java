package question1;

/************************************************************
 * Name: Junior Jeremiah
 * Date: 1/30/2026
 * Assignments:
 * Class Number:
 * Description:
 ************************************************************/
public abstract class Employee {

    private String name;
    private String role;
    private double tipsEarned;
    private CashRegister cashRegister;

    public Employee(String name, String role, double tipsEarned, CashRegister cashRegister){
        super();
        this.name = name;
        this.role = role;
        this.tipsEarned = tipsEarned;
        this.cashRegister = cashRegister;
    }

    public String getName(){
        return name;
    }

    public String getRole(){
        return role;
    }

    public abstract void receiveTips();

    public double getTipsEarned(){
        return tipsEarned;
    }

    public CashRegister getCashRegister(){
        return cashRegister;
    }

}
