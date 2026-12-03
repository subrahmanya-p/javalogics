package sort;

import java.util.Arrays;

public class MergeSort {

	public static void merge(int arr[], int low, int mid, int high) {                                                                
		int left = low;
		int index = 0;
		int right = mid + 1;
		int temp[] = new int[high - low + 1];
		while (left <= mid && right <= high) {
			if (arr[left] <= arr[right]) {
				temp[index] = arr[left++];
			} else {
				temp[index] = arr[right++];

			}
			index++;

		}
		while (left <= mid) {
			temp[index++] = arr[left++];

		}
		while (right <= high) {
			temp[index++] = arr[right++];

		}
		for (int i = 0; i < temp.length; i++) {
			arr[low + i] = temp[i];

		}

	}

	public static void devide(int arr[], int low, int high) {
		if (low < high) {
			int mid = (low + high) / 2;
			devide(arr, low, mid);
			devide(arr, mid + 1, high);
			merge(arr, low, mid, high);
		}
	}

	public static void main(String[] args) {
		int[] arr = { 1, 2, 4, 5, 3, 3, 2, 455, 9 };
		System.out.println("Before Sorting :" + Arrays.toString(arr));
		devide(arr, 0, arr.length - 1);
		System.out.println("After Sorting :" + Arrays.toString(arr));
	}

}
