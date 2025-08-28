/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author BED
 */
/**
 * SimpleArrayList - A simple array-based list with basic operations
 */

public class javaapplication1 {
    private int[] array;
    private int size;
    
 
    public javaapplication1() {
        array = new int[10];  
        size = 0;
    }
    
    
    public void add(int value) {
        if (size < array.length) {
            array[size] = value;
            size++;
            System.out.println("add: " + value);
        } else {
            System.out.println("Array is full!");
        }
    }
    
    
    public int poll() {
        if (size == 0) {
            System.out.println("Array is empty!");
            return -1;
        }
        
        int first = array[0];
        
        for (int i = 0; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        size--;
        System.out.println("poll: " + first);
        return first;
    }
    
   
    public int peek() {
        if (size == 0) {
            System.out.println("Array is empty!");
            return -1;
        }
        System.out.println("peek: " + array[0]);
        return array[0];
    }
    
    // Remove last element
    public int pop() {
        if (size == 0) {
            System.out.println("Array is empty!");
            return -1;
        }
        
        int last = array[size - 1];
        size--;
        System.out.println("pop: " + last);
        return last;
    }
    
    
    public void show() {
        System.out.print("list: ");
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
    
    
    public static void main(String[] args) {
        javaapplication1 list = new javaapplication1 ();
        
       
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.show();
        
       
        list.peek();
        
       
        list.poll();
        list.show();
        
        
        list.pop();
        list.show();
        
      
        list.add(6);
        list.add(7);
        list.show();
    }
}