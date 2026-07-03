package resumeonline.util;

import java.util.Scanner;

public class InputHelper {

    private static final Scanner sc = new Scanner(System.in);

    // Nhập chuỗi
    public static String inputString(String message) {

        System.out.print(message);
        return sc.nextLine().trim();
    }

    // Nhập số nguyên
    public static int inputInt(String message) {

        while (true) {

            try {

                System.out.print(message);
                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Vui lòng nhập số nguyên!");
            }
        }
    }

    // Nhập số thực
    public static double inputDouble(String message) {

        while (true) {

            try {

                System.out.print(message);
                return Double.parseDouble(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Vui lòng nhập số!");
            }
        }
    }

    // Nhập lựa chọn menu
    public static int inputChoice(int min, int max) {

        while (true) {

            int choice = inputInt("Nhập lựa chọn: ");

            if (choice >= min && choice <= max) {
                return choice;
            }

            System.out.println("Lựa chọn không hợp lệ!");
        }
    }
}