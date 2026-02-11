import java.util.Scanner;

    public static void main(String args[]) {
        Scanner dhilruk = new Scanner(System.in);
        System.out.print("Enter your name: "); 
        String name = dhilruk.nextLine();
        System.out.println("Hello, " + name);
        System.out.print("Enter your age: ");
        int age = dhilruk.nextInt();
        System.out.println("You are " + age + " years old.");

        dhilruk.close();
    }
}