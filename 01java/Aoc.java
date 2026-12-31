import java.util.Scanner;

public class Aoc {
    public static void main(String[] args) {
        // Area of a Circle 
        Scanner sc = new Scanner(System.in);
        float red = sc.nextFloat();
        float area = 3.14f * red * red;
        System.out.println(area);
    }
}
