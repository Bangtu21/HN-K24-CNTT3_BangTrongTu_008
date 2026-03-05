package cau2;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.printf("Nhập số lượng: ");
        int n=Integer.parseInt(sc.nextLine());

        if (n<=0){
            System.out.println("Lỗi: Số lượng sinh viên không hợp lệ");
            return;
        }

        ArrayList<Integer> arr = new ArrayList<>();

        Map<Integer, Integer> map = new HashMap<>();

        //Nhaap
        for (int i=0; i< n; i++){
            System.out.printf("Nhập số thứ %d: ", i+1);
            int number = Integer.parseInt(sc.nextLine());
            arr.add(number);
        }

        //Sắp xếp
        for (int i = 0; i < arr.size(); i++) {
            for (int j = 0; j < arr.size() - i -1; j++) {
                if (arr.get(j) > arr.get(j+1)){
                    int temp = arr.get(j);
                    arr.set(j, arr.get(j+1));
                    arr.set(j+1, temp);
                }
            }
        }

        //Thêm vào map
        for (Integer e: arr){
            if(map.containsKey(e)){
                map.put(e, map.get(e)+1);
            }else{
                map.put(e, 1);
            }
        }

        //In số lần xuất hiện
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " Xuất hiện: " + entry.getValue() + " lần");
        }

//        Set<Integer> listKeys = map.keySet();
//        for (Integer key : listKeys){
//            System.out.println(key + " Xuất hiện: " + map.get(key) + " lần");
//        }
        int maxKey = 0;
        int maxValue = Integer.MIN_VALUE;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxKey){
                maxKey = entry.getValue();
                maxValue = entry.getKey();
            }
        }
        System.out.println("Số xuất hiện nhiều nhất: " + maxValue +"("+maxKey+"lần)");



    }
}
