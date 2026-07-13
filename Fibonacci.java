package weeklyassign;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1=0;
		int num2=1;
		int num3= 0;
		int count=10;
		System.out.println(num1+" "+num2+" ");
		count= count-2;
		for(;count>0;count--)
		{
			num3=num1+num2;
			System.out.print(num3+" ");
			num1=num2;
			num2=num3;
			

	}

}
}