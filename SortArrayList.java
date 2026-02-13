import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;

public class SortArrayList {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		ArrayList<Integer> arr=new ArrayList<Integer>();
		
		System.out.println("Enter N: ");
		int n=sc.nextInt();
		
		for(int i=0;i<n;i++) {
			arr.add(sc.nextInt());
		}
		
		Collections.sort(arr);
		
		System.out.println("Sorted ArrayList is : ");
		
		for (Integer i : arr) {
			System.out.println(i);
			
		}
		
			
		
		

	}

}
