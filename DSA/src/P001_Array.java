import java.util.Scanner;

public class P001_Array {
	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 5 };
		for (int index = 0; index < a.length; index++) {
			System.out.println(a[index]);
		}
		int ar[][] = { { 1, 2, 3 }, { 4, 5, 6, }, { 7, 8, 9 } };
		for (int i = 0; i < ar.length; i++) {
			for (int j = 0; j < ar.length; j++) {
				System.out.print(ar[i][j] + " ");
			}
			System.out.println();
		}
		int ar1[][] = { { 1, 2, 3 }, { 4, 5 }, { 7, 8, 9, 10 } };
		for (int i = 0; i < ar1.length; i++) {
			for (int j = 0; j < ar1[i].length; j++) {
				System.out.print(ar1[i][j] + " ");
			}
			System.out.println();
		}

		Scanner sc = new Scanner(System.in);
		System.out.println("enter arr size : ");
		int row = sc.nextInt();

		System.out.println("enter arr size : ");
		int col = sc.nextInt();

		int a1[][] = new int[row][col];
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				System.out.print("enter element a[" + i + "][" + j + "] : ");
				a1[i][j] = sc.nextInt();
			}
		}
		int a2[][] = new int[row][col];
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				System.out.print("enter element a[" + i + "][" + j + "] : ");
				a2[i][j] = sc.nextInt();
			}
		}

		int a3[][] = new int[row][col];
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				a3[i][j] = a1[i][j] + a2[i][j];
			}
		}

		System.out.println("addition of array : ");
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				System.out.print(a3[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println();

		int am[][] = new int[row][col];
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				int sum = 0;
				for (int k = 0; k < col; k++) {
					sum += a1[i][k] * a2[k][j];
				}
				am[i][j] = sum;
			}
		}

		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				System.out.print(am[i][j] + " ");
			}
			System.out.println();
		}

	}
}
