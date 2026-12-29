
public class P004_OrderAgnosticBinary {
	public static void main(String[] args) {
//		int a[] = { -67, -45, -32, 0, 2, 7, 45, 67, 89, 90 };
		int a[] = { 99, 89, 67, 45, 23, 12, 8, 0, -9, -12, -34 };
		int e = 89;
		int ans = orderAgnosticSearch(a, e);
		System.out.println(ans);
	}

	static int orderAgnosticSearch(int a[], int e) {
		int start = 0;
		int end = a.length - 1;
		// find whether array is sorted in ascending or descending
		boolean isAsc = a[start] < a[end];

		while (start <= end) {
			int midEle = start + (end - start) / 2;

			if (a[midEle] == e) {
				return midEle;
			}
			if (isAsc) {
				if (e < a[midEle]) {
					end = midEle - 1;
				} else {
					start = midEle + 1;
				}
			} else {
				if (e > a[midEle]) {
					end = midEle - 1;
				} else {
					start = midEle + 1;
				}
			}
		}
		return -1;
	}
}
