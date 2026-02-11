package activity1;

import java.util.Scanner;

public class areas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Scanner sc = new Scanner(System.in);

	     System.out.print("Enter length: ");
	     int length = sc.nextInt();

	     System.out.print("Enter width: ");
	     int width = sc.nextInt();

	     int area = length * width;
	     int perimeter = 2 * (length + width);

	     System.out.println("Area = " + area);
	     System.out.println("Perimeter = " + perimeter);

	}

}
