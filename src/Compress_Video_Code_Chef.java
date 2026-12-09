public class Compress_Video_Code_Chef {
    public static void main(String args[]) {
        int arr[] = {5,5};
        int count = 0;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            if (arr.length == 1) {
                count++;
            }
            else if(arr[i] == arr[i + 1]) {
                count++;
            }
        }
        System.out.println(count);
    }
}
