import java.util.Scanner;
public class Lift{
    public static void main(String[] args){
        int currentFloor;
        int targetFloor;
        boolean holdButton;

        Scanner sc = new Scanner(System.in);

        System.out.println("طبقه خود را مشخص کنید (1 تا 5)");
        int currentFloor = sc.nextInt();
 
        System.out.println("طبقه هدف را مشخص کنید (1 تا 5)");
        int targetFloor = sc.nextInt();
 
        System.out.println("دکمه نگهدارنده را بزنید (1 تا 5)");
        boolean hlodButton = sc.next/boolean();

        if (targetFloor < 1 || trgetFloor > 5){
        System.out.print("طبقۀ هدف معتبر نیست");
        return;
        }
       
        if (!holdButton){
        System.out.println("میرویم طبقه " + targetFloor);
        System.out.println("طبقه نهایی " + targetFloor);           
         return;
        }

        if(currentFloor < targetFloor){
        finalFloor = currentFloor + 1;
        }else if (urrentFloor > targetFloor){
        finalFloor = currentFloor - 1;
        }else {
         finalFloor = currentFloor;
        }

         if (finalFloor < 1 || finalFloor>5){
         System.out.println("حرکت خارج از محدوده است")
          return;
         }

          System.out.println("طبقه نهایی: " + finalFloor);
    
    }
}