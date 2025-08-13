/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package check;
import java.util.*;
public class CHECK {
    public static void main(String[] args){
        int a;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number:");
        a=sc.nextInt();
        if (a>0){
            System.out.println("Positive Number");
        }
        else if (a<0){
            System.out.println("Negative Number");
        }
        else {
            System.out.println("Zero");
        }
    }
    
}
