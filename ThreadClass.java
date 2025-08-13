/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package threadclass;

// STEP-1: Extending Thread Class

public class ThreadClass extends Thread {
    //STEP-2: Overriding run() method
    public void run(){
        System.out.println("Thread is created");
    }
        
    public static void main(String[] args) {
        // 3. Creating object of ThreadClass
        ThreadClass r=new ThreadClass();
        // STEP-4: Invoking the thread
        r.start();// start() method indirectly invokes the run() method..
    }
    
}
