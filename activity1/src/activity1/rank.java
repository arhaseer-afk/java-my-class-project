package activity1;
import java.util.Scanner;

public class rank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.print("Enter mark: ");
	     int marks = sc.nextInt();
	     
		if(marks >=90){
			System.out.println("grade A");
		}
		
		else if (marks>=75) {
			System.out.println("grade B");
		}
		
		else if (marks>=50) {
			System.out.println("grade C");
	}
	
		else {
			System.out.println("FAIL");
		}
			
		}
}
