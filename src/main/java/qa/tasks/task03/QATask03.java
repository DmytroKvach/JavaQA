package qa.tasks.task03;

public class QATask03 {

    static int[] arr = new int[10];

    public static void fillArray() {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i * i;
        }
    }

    public static void printArray(int start, int end) {
        if (start > end || start < 0 || end > arr.length - 1) {
            throw new IllegalArgumentException("!!! ----- Invalid data");
        }

        for (int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
