package predictoutput;

public class Output2 {
    public static void main(String args[]){
        int i=0;
        int sum=0;
        while(i < 100){
            sum=sum+i;
            sum=i+sum;
            i++;
        }
        System.out.print("Sum is " + sum);
    }
}
