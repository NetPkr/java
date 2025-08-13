/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package abstract_class;
abstract class Animal{
    String color;
    Animal(){//Abstract class constructor
        color="Brown";
        System.out.println("Abstract Class Constructor");
        
    }
       
    void eat(){
        System.out.println("Animal Eats");
    }
    abstract void walk();
}
class Horse extends Animal{
    void change(){
        this.color="Dark Brown";
    }
    void walk(){
        System.out.println("Walks on 4 legs");
        
    }
}
class Chicken extends Animal{
    void change(){
        this.color="Yellow";
    }
    void walk(){
        System.out.println("Walks on 2 legs");
    }
}
public class ABSTRACT_CLASS {
    public static void main(String[] args) {
        Horse pony=new Horse();
        System.out.println(pony.color);
        pony.eat();
        pony.walk();
        pony.change();
        System.out.println(pony.color);
    }
    
}
