package question1;

/************************************************************
 * Name: Junior Jeremiah
 * Date: 1/30/2026
 * Assignments:
 * Class Number:
 * Description:
 ************************************************************/
public class Server extends Employee implements Servable{

    public Server(String name, String role, double tipsEarned, CashRegister cashRegister){
        super(name,role, tipsEarned, cashRegister);
    }
    @Override
    public void takeOrder() {

    }

    public void serve(){

    }

    public void processPayment(){

    }

    public void receiveTips(){

    }
}
