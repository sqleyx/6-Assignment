import java.util.Scanner;

public class task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String[] words = s.split(" ");

        String result = "";

        for (int i = 0; i < words.length; i++) {
            result += words[i].substring(0, 1).toUpperCase()
                    + words[i].substring(1) + " ";
        }

        System.out.println(result.trim());
    }
}
