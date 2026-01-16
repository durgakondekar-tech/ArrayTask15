//Problem Statement: Count the number of even and odd elements present in a 2D array.
package ArrayTask;
import java.util.Scanner;
public class Task1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//for input rows and cols
		int rows = sc.nextInt();
		int cols = sc.nextInt();
		
		int[][] arr = new int[rows][cols];
		int even=0,odd=0;
		
		//2d array elements
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				arr[i][j]= sc.nextInt();
				
				//to check whether elements even or odd
				if(arr[i][j]%2==0) {
					even++;
				}
				else {
					odd++;
				}
			}
		}
		
		//result
		System.out.println("EVEN = " +even);
		System.out.println("ODD = " +odd);
		
		sc.close();
	}
}
