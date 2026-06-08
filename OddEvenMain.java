//Check whether given number is even or odd
import java.util.Scanner;
class OddEven{
	int n;
	OddEven(int n){
		this.n=n;
	}
	void OE(){ 
		if(n%2==0){
			System.out.print("The number is Even");

		}else{
			System.out.print("The number is Odd");

		}	
	}
	
}
class OddEvenMain{
	public static void main(String args[]){
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter the Number:");
		int n=sc.nextInt();
		OddEven t1= new OddEven(n);
		t1.OE();

	}
}
