package in.ashokit;

public class UpiPayment implements IPayment 
{

	@Override
	public String pay(double amount) 
	{
		// logic
		return "Payment successful through UPI";
	}
	
}
