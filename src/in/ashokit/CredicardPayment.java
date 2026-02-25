package in.ashokit;

public class CredicardPayment implements IPayment 
{	
	@Override
    public String pay(double amount) {
        return "Credit Card payment of ₹" + amount + " successful";
    }
	
}
