package Workshop;
import java.util.Scanner;

public class question5 {
	public static void main (String [] args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("Enter side: ");
        double side = sc.nextDouble();

        double area = side * side;

        System.out.println("Area of square = " + area);

        sc.close();
		
	}
}
