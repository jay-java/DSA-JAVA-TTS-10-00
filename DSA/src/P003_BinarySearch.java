
public class P003_BinarySearch {
	public static void main(String[] args) {
		int a[] = { -67, -45, -32, 0, 2, 7, 45, 67, 89, 90 };
		int e = -45;
		int ans = binarySearchArray(a, e);
		System.out.println(ans);
	}

	static int binarySearchArray(int a[], int e) {
		int start = 0;
		int end = a.length - 1; // 9
		while (start <= end) {
			int midEle = start + (end - start) / 2;
			if (e < a[midEle]) {
				end = midEle - 1;
			} else if (e > a[midEle]) {
				start = midEle + 1;
			} else {
				return midEle;
			}
		}
		return -1;
	}
}
