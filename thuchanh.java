package thuchanhSS5;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class thuchanh {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] ID  = new String[100] ;
        String regex = "B\\d(7)";
        int choice = 0;
        do {
            System.out.println("-----------Menu------------");
            System.out.println("1.Hiển thị menu");
            System.out.println("2.Thêm mới");
            System.out.println("3.Cập nhập");
            System.out.println("4.Xóa");
            System.out.println("5.Tìm kiếm");
            System.out.println("6.Exit");

            System.out.print("Nhập lựa chọn : \n");
            choice = sc.nextInt();


            switch (choice){
                case 1:
                    System.out.println("danh sách MSSV hiện có");

                        for (int i = 0; i < ID.length; i++) {
                            System.out.printf("MSSV :%s\n",ID[i]);
                        }
                    break;
                case 2:
                    System.out.println("Nhập số MSSV cần thêm :");
                    String newID = sc.nextLine().trim();


                    Pattern pattern = Pattern.compile(regex);
                    Matcher matcher = pattern.matcher(newID);

                    while (!matcher.matches()){
                        System.out.println("Nhập lại số MSSV cần thêm :");
                         newID = sc.nextLine().trim();

                    }
                    System.out.println("MSSV hợp lệ ");

                    int currentsize = 0 ;
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    System.out.println("Nhập MSSV cần tìm :");
                    String s = sc.nextLine();

                    for (int i = 0; i < ID.length; i++) {
                        if(ID[i].equals(s)){
                            System.out.println("MSSV cần tìm : "+ ID[i]);
                            break;
                        }
                    }
                    break;
                case 6:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Nhập sai lựa chọn .vui lòng nhập lại!");

            }
        }while(choice > 7);
    }
}
