/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hierarchial.inheritance;
public class HIERARCHIALINHERITANCE {
    public static void main(String[] args) {
        Mammal dog =new Mammal();
        dog.eat();
        dog.breathe();
        dog.walk();
    }
    
}
class Animal{
    String color;
    void eat(){
        System.out.println("eats");
    }
    void breathe(){
        System.out.println("breathes");
    }
}
class Mammal extends Animal{
    void walk(){
        System.out.println("walks");
    }
}
class Bird extends Animal{
    void fly(){
        System.out.println("flys");
    }
}
class Fish extends Animal{
    void Swim(){
        System.out.println("Swims");
    }
}

