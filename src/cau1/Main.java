package cau1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> list = new ArrayList<>();

        System.out.printf("Nhập số lượng sinh viên: ");
        int n=Integer.parseInt(sc.nextLine());
        if (n<=0){
            System.out.println("Lỗi: Số lượng sinh viên không hợp lệ");
            return;
        }

        for (int i = 0; i < n; i++) {
            System.out.printf("Nhập tên sinh viên thứ %d: ", i+1);
            list.add(sc.nextLine());
        }

        System.out.println(list);

        //Tìm tên dài nhất
        for (String s: list){
            int max = s.length();
            for (String a: list){
                if (a.length()> max){
                    max = a.length();
                    System.out.println("Longest Name: "+ a);
                    return;
                }
            }
        }

    }
}
