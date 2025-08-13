/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package array;
import java.util.*;
public class ARRAY {
    public static void main(String[] args) {
        int sum=0;
        int product=1;
        int r[]=new int[10];
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Size of Array: ");
        int size=sc.nextInt();
        for (int i=0;i<size;i++){
            System.out.println("Enter Number: ");
            r[i]=sc.nextInt();
        }
        for (int i=0;i<size;i++){
            sum=sum+r[i];
            product=product*r[i];
            //System.out.println(r[i]);
        }
        System.out.println("Sum of Elements of Array= "+sum);
        System.out.println("Product of Elements of Array= "+product);
       
    }
    
}
