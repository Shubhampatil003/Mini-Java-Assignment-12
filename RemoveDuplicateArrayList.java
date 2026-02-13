import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class RemoveDuplicateArrayList {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		ArrayList<Integer> arr=new ArrayList<Integer>();
		
		System.out.println("Enter N:");
		int n=sc.nextInt();
		
		for(int i=0;i<n;i++) {
			arr.add(sc.nextInt());
		}
		
		ArrayList<Integer> result=new ArrayList<Integer>();
		
		for (Integer i : arr) {
			if(!result.contains(i))
				result.add(i);
			
		}
		System.out.println("ArrayList After Removing Duplicates : ");
		System.out.println(result);
	}

}
