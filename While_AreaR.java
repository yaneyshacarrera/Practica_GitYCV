
import static java.time.Clock.system;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author pomuch38
 */
public class While_AreaR {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
    Scanner scanner = new Scanner (System.in);
    
    int base, altura, area;
    int n = 1;
    
    while (n<=50){
   System. out.println ("Teclee la base del rectangulo>:");     
   base = scanner.nextInt();
   
   System. out.println("Teclee la altura del rectangulo:");
   altura = scanner.nextInt();
    area = base * altura;
    
    System. out.println("El area del rectangulo es:" + area);
    
    n = n + 1;

       }
    
    }
      
}