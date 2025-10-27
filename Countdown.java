
import java.awt.Toolkit;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Arin
 */
public class Countdown {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner in = new Scanner(System.in);

        System.out.println("Contdown from:");
        int count = in.nextInt();
        
        System.out.println("\nSTARTING!!!");
        
        while (count >= 1){
            System.out.println(count);
            try { 
                Thread.sleep(1000);
            } catch (InterruptedException err) {
            }
            count--;
        }
        System.out.println("KABBOOOOM!!!");
        Toolkit.getDefaultToolkit().beep();
    }
    
}
