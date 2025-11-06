
import java.util.Scanner;

public class PruebaPersona {
   
  public static void main (String args[]) {
      Scanner scan = new Scanner(System.in);
      
      System.out.println("introduce tu edad: ");
      int myEdad = scan.nextInt();
 
    Persona miPersona = new Persona(myEdad);
  
    miPersona.calcularEdad();

  } 
}