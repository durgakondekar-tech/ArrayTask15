//check whether a given sequence matrix is an identity matrix

package ArrayTask;
import java.util.Scanner;
public class Task3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("ENTER NUMBER OF ROWS");
		int rows = sc.nextInt();
		
		System.out.println("ENTER NUMBER OF COLUMNS");
		int cols = sc.nextInt();
		
		int[][] matrix = new int[rows][cols];
		
		System.out.println("ENTER MATRIX ELEMENTS");
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				matrix[i][j]=sc.nextInt();
			}
		}
		
		//check identity
		boolean isIdentity=true;
		
		if(rows!= cols) {
			isIdentity = false;
		}else {
			for(int i=0;i<rows;i++) {
				for(int j=0;j<cols;j++) {
					if(i==j && matrix[i][j] !=1) {
						isIdentity=false;
						break;
					}
					
					if(i!=j && matrix[i][j]!=0) {
						isIdentity = false;
						break;
					}
				}
			}
		}
		
		if(isIdentity) {
			System.out.println("THE ENTERED MATRIX IS IDENTITY MATRIX");
		}
		else
		{
			System.out.println("THE ENTERED MATRIX IS NOT AN IDENTITY MATRIX");
		}
		
		sc.close();
	}
}
