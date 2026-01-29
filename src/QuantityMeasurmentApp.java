import java.util.*;

public class QuantityMeasurmentApp {
    static class Feet {

        final double value;
        public Feet(double value) {
            this.value = value;
        }

        public double getValue() {
            return value;
        }
        @Override
        public boolean equals(Object obj) {

            if (this == obj)
                return true;

            if (obj == null || getClass() != obj.getClass())
                return false;

            Feet other = (Feet) obj;

            return Double.compare(this.value, other.value) == 0;

        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first value in feet:");
        double n1 = sc.nextDouble();

        System.out.println("Enter second value in feet:");
        double n2 = sc.nextDouble();

        Feet f1 = new Feet(n1);
        Feet f2 = new Feet(n2);

        boolean result = f1.equals(f2);

        System.out.println("Are both values equal? " + result);


       /* Scanner sc = new Scanner(System.in);
        System.out.print("Enter numner1 : ");
        n1=sc.nextInt();
        System.out.println("Enter numner2 : ");
        n2=sc.nextInt();
        if (n1!=n2) {
            System.out.print("Not equal");
        } else {
            System.out.print("Both are equal");
        }
    }*/
    }
}