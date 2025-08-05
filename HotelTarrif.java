package task5;

import java.util.Scanner;

public class HotelTarrif {
	
	public static void main(String args[]) {
		
		Scanner ob = new Scanner(System.in);
		int month=ob.nextInt();
		float rent=ob.nextFloat();
		int numOfdays=ob.nextInt();
		
		float tarrifAmt=1.00f;
		float totalRent=(float)rent * (float)numOfdays;
		
		switch(month) {
		case 4,5,6,11,12: 
				tarrifAmt = ((totalRent*20)/100);
				totalRent=totalRent+tarrifAmt;
				System.out.printf("%.2f%n",totalRent);
//			break;
		default:
			System.out.printf("%.2f%n",totalRent);
//			break;
		}
		
	}

}
