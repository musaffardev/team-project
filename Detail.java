 import java.util.Scanner;
 /**
  * Detail
  */
 public class Detail {
 
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Your Full Name:");
        String name = sc.nextLine();
        System.out.println("Enter Your Age:");
        int Age = sc.nextInt();
        System.out.println("Enter Your Address: ");
        String address = sc.nextLine();
        sc.nextLine();
    
        System.out.println("Name: "+name);
        System.out.println("Age: "+Age);
        System.out.println("Address: "+address);
    }

 }

