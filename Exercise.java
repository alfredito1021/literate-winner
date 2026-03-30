import java.util.Scanner;
public class Exercise {
  public static void main (String[]args)
  {
    
     Scanner keyboard = new Scanner(System.in);
    System.out.print("Enter name: ");
    String name = keyboard.nextLine();
    System.out.print("Enter last name: ");
    String last = keyboard.nextLine();
    printName(name, last);
    }
    public static void printName(String firstName, String lastName)
    {
        System.out.println(lastName + ", " + firstName);
    }

    }
