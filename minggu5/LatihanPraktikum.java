package minggu5;

public class LatihanPraktikum {

    int maxDC(int arr[], int l, int r) {
        if (l == r) {
            return arr[l];
        }
        int mid = (l + r) / 2;
        int leftMax = maxDC(arr, l, mid);
        int rightMax = maxDC(arr, mid + 1, r);
        return (leftMax > rightMax) ? leftMax : rightMax;
    }

    int minDC(int arr[], int l, int r) {
        if (l == r) {
            return arr[l];
        }
        int mid = (l + r) / 2;
        int leftMin = minDC(arr, l, mid);
        int rightMin = minDC(arr, mid + 1, r);
        return (leftMin < rightMin) ? leftMin : rightMin;
    }

    double rataBF(int arr[]) {
        double total = 0;
        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }
        return total / arr.length;
    }
}