package cau3;

import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        System.out.printf("Nhập một số bất kỳ(Không được âm): ");
        int n=sc.nextInt();

        //Nếu n==0 thì in kết quả luôn
        if (n==0){
            System.out.println("0");
            return;
        }

        //Nếu n<0 thì báo lỗi
        if (n<0){
            System.out.println("Lỗi: Số không hợp lệ");
            return;
        }

        while(n>0){
            stack.push(n%2); //đẩy phần dư vào stack
            n/=2;
        }

        //In
        while (!stack.isEmpty()){
            System.out.printf("%d", stack.pop());
        }
    }
}
