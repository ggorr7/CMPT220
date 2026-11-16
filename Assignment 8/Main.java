/*
Remember that stacks/queues/linkedlists all work super similarly to arraylists, so i bet you $10 you could reference earlier HW if you get stuck....

1. Take the stack I created and find the maximum and minimum value
2. Find out how many elements were in the stack

3. Find the middle value of the linkedlist I created

4. Implement a real life example of any of the structures and do at least 3 operations to it
*/

import java.util.Stack;

import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        Stack<Integer> stax = new Stack<>();
        
        stax.push(70);
        stax.push(34);
        stax.push(807);
        stax.push(61);
        stax.push(28);
        stax.push(563);
        stax.push(492);
        stax.push(386);
        
        // question 1 (functions below) 
        System.out.println("Max: " + find_max(stax));
        System.out.println("Min: " + find_min(stax));

        // question 2
        System.out.println("Size: " + stax.size());

        LinkedList<Integer> linky = new LinkedList<>();

        linky.add(10);
        linky.add(20);
        linky.add(30);
        linky.add(40);
        linky.add(50);

        // question 3
        Integer size = linky.size();
        Integer middle = linky.get(size/2);
        System.out.println("The middle value is "+ middle);

        // question 4
        LinkedList<String> name = new LinkedList<>();

        name.add("G"); 
        name.add("R");
        name.add("A");
        name.add("C");
        name.add("E");

        System.out.println("My name in linked list form is " + name);
        System.out.println("The first letter of my name is " + name.peek());
        name.pop(); 
        System.out.println("If you remove it, you get the word " + name);
        name.add("C"); 
        name.add("A"); 
        name.add("R");
        System.out.println("Vroom! Vroom! My name is now " + name + " which is " + name.size() + " letters long.");

    } 

    public static int find_max(Stack<Integer> s) {
        int max = s.peek();
        for (int x : s) {
            if (x > max) {
                max = x;
            }
        }
        return max;
    }    
    
    public static int find_min(Stack<Integer> s) {
        int min = s.peek();
        for (int x : s) {
            if (x < min) {
                min = x;
            }
        }
        return min;
    }

} 
