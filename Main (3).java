public class Main {
    public static void main(String[] args) {
        int[] array = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("Original:");
        QuickSort.printArray(array);
        QuickSort.quickSort(array, 0, array.length - 1);
        System.out.println("Sorted:");
        QuickSort.printArray(array);
    }
}