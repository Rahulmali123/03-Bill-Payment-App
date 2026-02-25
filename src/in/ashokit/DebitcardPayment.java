package in.ashokit;

public class DebitcardPayment implements IPayment 
{

	@Override
	public String pay(double amount) 
	{
		// logic
		return "Payment successful through Debit card";
	}
	
}
