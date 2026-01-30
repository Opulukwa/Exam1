package question1;

/************************************************************
 * Name: Junior Jeremiah
 * Date: 1/30/2026
 * Assignments:
 * Class Number:
 * Description:
 ************************************************************/
public class Chef extends Employee implements Cookable{


    public Chef(String name, String role, double tipsEarned, CashRegister cashRegister) {
        super(name, role, tipsEarned, cashRegister);
    }

    public void cook(){

    }

    @Override
    public void receiveTips() {

    }
}
