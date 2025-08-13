/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package factorial;
import java.util.*;
public class FACTORIAL {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n;
        int fac;
        System.out.println("Enter the number whose factorial you want to find:");
        n=sc.nextInt();
        fac=1;
        while(n>0){
            fac=fac*n;
            n=n-1;
                    
        }
        System.out.println("Factorial:"+fac);
    }
    
}
