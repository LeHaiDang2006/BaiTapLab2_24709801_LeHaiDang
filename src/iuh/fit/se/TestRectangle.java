/**
 * @description Test class for Rectangle.
 *              This class contains the main method to test Rectangle objects.
 *              It allows the user to input length and width,
 *              then prints out perimeter, area, and rectangle details.
 * @author Le Hai Dang
 * @version 1.0
 * @created 28-Aug-2025 11:55:00 PM
 */

package iuh.fit.se;

import java.util.Scanner;

public class TestRectangle {

    /**
     * The entry point of the program.
     * This method allows the user to input rectangle length and width from keyboard,
     * then prints the length, width, perimeter, area, and the rectangle details.
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập dữ liệu từ bàn phím
        System.out.print("Nhập chiều dài: ");
        double dai = sc.nextDouble();

        System.out.print("Nhập chiều rộng: ");
        double rong = sc.nextDouble();

        try {
            // Tạo đối tượng hình chữ nhật
            Rectangle rect = new Rectangle(dai, rong);

            // In ra thông tin hình chữ nhật
            System.out.println("Chiều dài: " + rect.getDai());
            System.out.println("Chiều rộng: " + rect.getRong());
            System.out.println("Chu vi: " + rect.getPerimeter());
            System.out.println("Diện tích: " + rect.getArea());

            // In ra chuỗi biểu diễn đối tượng
            System.out.println(rect.toString());

        } catch (IllegalArgumentException e) {
            // Xử lý ngoại lệ nếu nhập sai dữ liệu
            System.out.println("Lỗi: " + e.getMessage());
        }

        sc.close();
    }
}