import java.util.ArrayList;
import java.util.Scanner;

public class MergeArraylist {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		ArrayList<Integer> arr=new ArrayList<Integer>();
		
		System.out.println("Enter N:");
		int n=sc.nextInt();
		
		for(int i=0;i<n;i++) {
			arr.add(sc.nextInt());
		}
		
		ArrayList<Integer> brr=new ArrayList<Integer>();
		System.out.println("Enter M:");
		int m=sc.nextInt();
		
		for(int i=0;i<m;i++) {
			brr.add(sc.nextInt());
		}
		
		arr.addAll(brr);
		
		System.out.println("Merged ArrayList is : ");
		System.out.println(arr);

	}

}
