import java.util.*;


public class CALCU {
public static void main(String[] args) {
    menu();

        
        
        }
        public static void menu() {
            Scanner me=new Scanner(System.in);
           
            int choice;
            do {
                System.out.println("              CALCULATOR            ");
                System.out.println();
                System.out.println("1               6             +");
                System.out.println("2               7             -");
                System.out.println("3               8             x");
                System.out.println("4               9             /");
                System.out.println("5               0             %");
                System.out.println();
                System.out.println("              CHOICES           ");
                System.out.println("1 : +");
                System.out.println("2 : -");
                System.out.println("3 : *");
                System.out.println("4 : /");
                System.out.println("5 : %");
                System.out.println("6 : Exit");
                System.out.println();
                
                System.out.println("First number");

                double num1 = me.nextDouble();
               System.out.println("Second number ");

                double num2 = me.nextDouble();
                System.out.println("Enter your choice");
                choice=me.nextInt();
                
               switch(choice) {
               case 1:
                    System.out.println("Your result is " +( num1 + num2) );
                    break;
               case 2:
                    System.out.println("Your result is " + (num1 - num2));
                    break;
               case 3:
                    System.out.println("Your result is " + (num1 * num2));
                    break;
                
               case 4:
                    System.out.println("Your result is " + (num1 / num2));
                    break;
               case 5:
                    System.out.println("Your result is " + (num1 % num2));
                   
                    break;
               case 6:
            	    System.out.println("Thank you for using  Saniya's  calculator <3 ");
            	    break;
               
               default:
                    System.out.println("Invalid chocie, Try again");
               }
            }while(choice != 6 );
    
            
            me.close();
            }
            
        }
	


