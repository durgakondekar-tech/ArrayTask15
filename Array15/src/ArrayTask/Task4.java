//multiply two matrices if possible and print the resulting matrix

package ArrayTask;
import java.util.Scanner;
public class Task4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//input for first matrix
		System.out.println("ENTER ROWS AND COLUMNS OF FIRST MATRIX:");
		int r1 = sc.nextInt();
		int c1 = sc.nextInt();
		
		//input for second matrix
		System.out.println("ENTER ROWS AND COLUMNS OF SECOND MATRIX:");
		int r2 = sc.nextInt();
		int c2 = sc.nextInt();
		
		//check multiplication of matrix if possible
		if(c1 != r2) {
			System.out.println("MATRIX MULTIPLICATION IS NOT POSSIBLE");
			return;
		}
		
		int[][] a = new int[r1][c1];
		int[][] b = new int[r2][c2];
		int[][] result = new int[r1][c2];
		
		//input first matrix
		System.out.println("ENTER ELEMENTS OF FIRST MATRIX");{
			for(int i=0;i<r1;i++) {
				for(int j=0;j<c1;j++) {
					a[i][j] = sc.nextInt();
				}
			}
			
		//input second matrix
		System.out.println("ENTER ELEMENTS OF SECOND MATRIX");{
			for(int i=0;i<r2;i++) {
				for(int j=0;j<c2;j++) {
					b[i][j] = sc.nextInt();
				}
			}
			
		//multiplication of matrix
			for (int i = 0; i < r1; i++) {
	            for (int j = 0; j < c2; j++) {
	                for (int k = 0; k < c1; k++) {
	                    result[i][j] += a[i][k] * b[k][j];
	                }
	            }
	        }

	        // Print result matrix
	        System.out.println("Result Matrix:");
	        for (int i = 0; i < r1; i++) {
	            for (int j = 0; j < c2; j++) {
	                System.out.print(result[i][j] + " ");
	            }
	            System.out.println();
	        }
	    }
		}
	}
}

	
	
	
	
	
	
	
	
	
