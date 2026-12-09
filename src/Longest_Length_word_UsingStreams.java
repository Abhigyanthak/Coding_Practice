import java.util.Arrays;
import java.util.Comparator;

public class Longest_Length_word_UsingStreams {
    public static void main(String args []){
        String s = "My name is Abhigyan";

        String LongestWord = Arrays.stream(s.trim().split("\\s+"))
                .max(Comparator.comparingInt(String::length))
                .orElse("");

        System.out.println(LongestWord);
    }

}
