import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class iterateArrayList {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		ArrayList<Integer> arr=new ArrayList<Integer>();
		
		System.out.println("Enter N:");
		int n=sc.nextInt();
		
		for(int i=0;i<n;i++) {
			arr.add(sc.nextInt());
		}
		
		Iterator<Integer> itr=arr.iterator() ;
		
		System.out.println("Given Data is :");
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		

	}

}
