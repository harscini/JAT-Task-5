package task5;
import java.util.Scanner;
public class LargestOfThree {
	public static void main(String[] args){
		  Scanner scanner= new Scanner(System.in);
		  
		  System.out.println("Enter first num");
		  int num1= scanner.nextInt();
		  System.out.println("Enter second num");
		  int num2= scanner.nextInt();
		  System.out.println("Enter third num");
		  int num3= scanner.nextInt();
		  
		  int large;
		  
		  if(num1 >= num2 && num1 >= num3) {
			  large=num1;
		  }else if(num2 >= num1 && num2 >= num3) {
			  large=num2;
		  }else {
			  large=num3;
		  }
		 System.out.println("Largest among three number is:" +large);
	}	 

}
