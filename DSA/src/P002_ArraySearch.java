
//linear
//binary

import java.util.Scanner;

public class P002_ArraySearch {
	public static void main(String[] args) {
		String name = "tops technologies";
		char c = 't';
		searchInString(name, c);

		int a[] = { 21, 234, 54, 12, 5, 34563, 345767, 456876, 67540, 856778, 9798, 32 };
		findMin(a);
		findMax(a);
//		Scanner sc = new Scanner(System.in);
//		System.out.println("enter element to saerch : ");
//		int num = sc.nextInt();
//		boolean res = searchInArray(a, num);
//		System.out.println(res);

	}

//	static boolean searchInArray(int a[], int num) {
//		boolean flag = false;
//		for (int index = 0; index < a.length; index++) {
//			if (num == a[index]) {
//				flag = true;
//			}
//		}
//		return flag;
//	}

//	static int searchInArrayIndex(int a[], int num) {
//		for (int index = 0; index < a.length; index++) {
//			if (num == a[index]) {
//				return index;
//			} else {
//				return -1;
//			}
//		}
//	}

	static void searchInString(String str, char c) {
		int counter = 0;
		for (int index = 0; index < str.length(); index++) {
//			char n[] = str.toCharArray();
			if (c == str.charAt(index)) {
				counter++;
			}
		}
		if (counter > 0) {
			System.out.println("yes : " + c + " matched :" + counter + " times");
		} else {
			System.out.println("not matched");
		}
	}

	static void findMin(int a[]) {
		int min = a[0];
		for (int index = 1; index < a.length; index++) {
			if (a[index] < min) {
				min = a[index];
				System.out.println(min + " at every iteration");
			}
		}
		System.out.println("MIn = " + min);
	}

	static void findMax(int a[]) {
		int max = a[0];
		for (int index = 1; index < a.length; index++) {
			if (a[index] > max) {
				max = a[index];
				System.out.println(max + " at every iteration");
			}
		}
		System.out.println("Max = " + max);
	}
}
