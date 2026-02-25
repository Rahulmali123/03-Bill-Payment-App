package in.ashokit;

public class BillCOllector  
{
	// this is variable
	private IPayment iPayment;
	
	public BillCOllector() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public BillCOllector(IPayment iPayment) {
		super();
		this.iPayment = iPayment;
	}
	
	// setter method used to set value to variable
	
//	public void setiPayment(IPayment iPayment) {
//		this.iPayment = iPayment;
//	}

	public void collectpay(double amount) 
	{
		// logic
		String status = iPayment.pay(amount);
		
		System.out.println(status);
	}
	
}
