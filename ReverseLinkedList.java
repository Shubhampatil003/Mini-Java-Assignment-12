import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class ReverseLinkedList {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		LinkedList<Integer> num=new LinkedList<Integer>();
		
		System.out.println("Enter no. of elements : ");
		int n=sc.nextInt();
		
		for (int i = 0; i < n; i++) {
			num.add(sc.nextInt());
			
		}
		
		System.out.println("Reversed Linklist is :");
		LinkedList<Integer> rev=new LinkedList<Integer>();
		
		for (Integer i : num) {
			rev.addFirst(i);
			
		}
		
		System.out.println(rev);
		

	}

}
