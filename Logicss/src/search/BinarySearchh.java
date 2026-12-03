package search;

import java.util.Arrays;

public class BinarySearchh {
	public static int searchBinary(int[] arr, int value) {
		int li = 0, hi = arr.length - 1;
		while (li <= hi) {
			int mid = (li + hi) / 2;
			if (arr[mid] == value) {
				return mid;

			} else if (arr[mid] < value) {
				li = mid + 1;

			}
			else {
				
			hi = mid - 1;
			}

		}
		return -1;

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 1, 2,3,4 };
		System.out.println(searchBinary(arr, 3));
		
	}
}
