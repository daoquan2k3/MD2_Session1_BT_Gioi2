import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập chiều rộng: ");
        float width = scanner.nextFloat();
        System.out.print("Nhập chiều cao: ");
        float height = scanner.nextFloat();


        //Diện tích hình chữ nhật
        double s = width * height;

        //Chu vi hình chữ nhật
        double c = 2 * (width + height);

        System.out.println("Diện tích = " + s);
        System.out.println("Chu vi = " + c);
    }
}