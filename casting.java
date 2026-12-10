/*
 This is a simple Java program to demonstrate type casting.

 */
class casting {
    public static void main(String[] args) {
        // Widening Casting (automatic)
        int intValue = 100;
        long longValue = intValue; // No data loss
        float floatValue = intValue; // No data loss
        double doubleValue = intValue; // No data loss

        System.out.println("Int Value: " + intValue);
        System.out.println("Long Value: " + longValue);
        System.out.println("Float Value: " + floatValue);
        System.out.println("Double Value: " + doubleValue);

        // Narrowing Casting (manual)
        double anotherDoubleValue = 99.99;
        int anotherIntValue = (int) anotherDoubleValue; // Data loss
        long anotherLongValue = (long) anotherDoubleValue; // Data loss
        float anotherFloatValue = (float) anotherDoubleValue; // Data loss

        System.out.println("Another Double Value: " + anotherDoubleValue);
        System.out.println("Another Int Value: " + anotherIntValue);
        System.out.println("Another Long Value: " + anotherLongValue);
        System.out.println("Another Float Value: " + anotherFloatValue);
         System.out.println("****************************");
                  System.out.println("****************************");

    }
}