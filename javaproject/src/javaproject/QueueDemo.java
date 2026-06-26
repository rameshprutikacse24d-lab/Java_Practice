package javaproject;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
     
	public static void main(String[] args) {
		
		Queue<String> queue = new LinkedList<>();
		
		queue.add("Rutika");
		queue.add("sahil");
        queue.add("Aman");
        
        System.out.println(queue);

	}
}
