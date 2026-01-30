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

        public static void demonstrateFeetEquality(double v1,double v2)
        {
            Feet f1 = new Feet(v1);
            Feet f2 = new Feet(v2);

            if(f1.equals(f2)){
                System.out.println("Both Feets value are equal");
            }
            else{
                System.out.println("Both Feeets value are not equal");
            }
        }
    }

    static class Inches{
        final double value;

        public Inches(double value)
        {
            this.value=value;
        }
        public double getValue()
        {
            return value;
        }
        @Override
        public boolean equals(Object obj)
        {
            if(this==obj){
                return true;
            }
            if(obj==null){
                return false; }
            Inches other = (Inches) obj;

            return Double.compare(this.value, other.value)==0;
        }



        //method to demonstrate Inches equality
        public static void demonstrateInchesEquality(double v1,double v2){

            Inches i1 = new Inches(v1);
            Inches i2 = new Inches(v2);

            if(i1.equals(i2)){
                System.out.println("Both Inches value are equal");
            }
            else{
                System.out.println("Both Inches value are not equal");
            }
        }

    }

    public static void main(String[] args) {

        /*
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first value in feet:");
        double n1 = sc.nextDouble();
        System.out.println("Enter second value in feet:");
        double n2 = sc.nextDouble();
        Feet f1 = new Feet(n1);
        Feet f2 = new Feet(n2);
        boolean result = f1.equals(f2);

        System.out.println("Are both values equal? " + result); */

        Feet.demonstrateFeetEquality(3,3);
        Inches.demonstrateInchesEquality(3,5);
    }
}