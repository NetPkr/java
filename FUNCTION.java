/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
// WAP TO SHOW PASS ARGUMENTS IN FUNCTION
package function;
import java.util.*;
public class FUNCTION{
    int n;
    void getdata(int m){
        n=m;
    }
    void putdata(){
        int i=n*n;
        System.out.println("The Square of Given Number is:"+i);
        
    }
    
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);// Creating Object of Scanner Class.
        int m;
        System.out.println("Enter a number:");
        m=scanner.nextInt();
        FUNCTION f=new FUNCTION();
        f.getdata(m);
        f.putdata();
        
    }
    
}
