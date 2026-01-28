import java.util.*;

public class QuantityMeasurmentApp {
    public static class Feet {

        final double value;
        public Feet(double value) {
            this.value = value;
        }

        public double getValue() {
            return value;
        }

        public boolean IsEquals(Feet obj1, Feet obj2) {
            if (obj1 == obj2) {
                return true;
            }
            if (obj1 == null || obj2 == null) {
                return false;
            }
            return Double.compare(obj1.value, obj2.value) > 0;

        }
    }

    public static void main(String[] args) {

        Feet f1 = new Feet(6);
        Feet f2 = new Feet(6);
        System.out.println(f1.equals(f2));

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