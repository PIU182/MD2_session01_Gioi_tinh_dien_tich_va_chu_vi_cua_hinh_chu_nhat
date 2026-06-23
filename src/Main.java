import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("NHập chiều dài hình chư nhật: ");
        float height = Float.parseFloat(input.nextLine());

        System.out.print("NHập chiều rộng hình chư nhật: ");
        float width = Float.parseFloat(input.nextLine());

        float area = height * width;
        float perimeter = 2 * (height + width);

        System.out.printf("Diện tích hình chữ nhật là: %f\n" + "Chu vi hình chữ nhật là: %f\n", area, perimeter);
    }
}
