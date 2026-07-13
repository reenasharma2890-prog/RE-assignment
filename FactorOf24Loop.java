package weeklyassign;

public class FactorOf24Loop {

	public static void main(String[] args) {
		int num= 24;
		
		System.out.println("Factorial of"+num+" ");
		for(int i=1;i<=num;i++)
			if(num%i==0) {
				
		System.out.println(i);
	}
}

}