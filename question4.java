package Workshop;

public class question4 {
	public static void main (String [] args) {
		int a =6;
		int b=4;
		int c=5;
		double s = (a + b + c) / 2;
		  System.out.println("Semi-perimeter of triangle = " + s);

        double area = Math.sqrt(s * (s-a) * (s-b) * (s-c));

        System.out.println("Area of triangle = " + area);
	}
}
