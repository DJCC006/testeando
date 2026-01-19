/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package skibidi;
import java.util.Scanner;
/**
 *
 * @author David
 */
public class Skibidi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner lea = new Scanner(System.in);
        lea.useDelimiter("\n");
        System.out.println("Ingrese su nombre porfavor: ");
        String name = lea.next();
        System.out.println("\nBienvenido "+name+"!");
        
        
        System.out.println("Esto es una modificacion para que lo lea monse");
        System.out.println("when haces tus momazos en repos de alguien más");
    }
    
}
