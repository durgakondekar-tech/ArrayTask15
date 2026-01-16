//2. Largest Element in Each Row Problem Statement: Find the largest element from each row of a matrix.
package ArrayTask;
import java.util.Scanner;
public class Task2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int rows = sc.nextInt();
		int cols = sc.nextInt();
		
		int[][]arr = new int[rows][cols];
		
		//read matrix elements
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				arr[i][j] = sc.nextInt();
			}
		}
		
		//find large elements from the row
		for(int i=0;i<rows;i++) {
			int max = arr[i][0];
			for(int j=0;j<cols;j++) {
				if(arr[i][j]>max) {
					max = arr[i][j];
				}
			}
			System.out.println(max + "");
		}
		sc.close();
	}
}
