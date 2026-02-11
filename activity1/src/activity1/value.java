package activity1;

import java.util.Scanner;

public class value {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (a > b) {
            System.out.println("Larger number is: " + a);
        } else {
            System.out.println("Larger number is: " + b);
        }
		

	}

}
