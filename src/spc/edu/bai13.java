package spc.edu;
import java.util.Scanner;
/**
 *
 * @author ADMIN
 */
public class bai13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int diem = 0;

        while (true) {
            System.out.print("nhap diem (0-10): ");
            diem = scanner.nextInt();

            if (diem >= 0 && diem <= 10) {
                break;
            }

            System.out.println("diem phai tu 0 den 10");
        }

        System.out.println("diem da nhap: " + diem);
        scanner.close();
    }
}

