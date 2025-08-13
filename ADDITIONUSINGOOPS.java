/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package addition.using.oops;
import java.util.*;

public class ADD {
    int a;
    int b; // Class Variable
    void inputdata(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter First Number:");
        a=sc.nextInt();
        System.out.println("Enter Second Number:");
        b=sc.nextInt();
        
    }
    void getdata(){
        System.out.println("Addition"+(a+b));
    }
    public static void main(String[] args) {
        ADDITIONUSINGOOOPS add= new ADDITIONUSINGOOPS();
    }
    
}
