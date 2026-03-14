import javax.imageio.metadata.IIOMetadataFormatImpl;
import java.util.Random;
import java.util.Scanner;

/*public class day2 {五位验证码
    static void main() {
        char [] chs = new char[52];
        for (int i = 0; i < chs.length; i++) {
            if(i<26){
                chs[i] = (char)(97+i);
            }else{
                chs[i] = (char)(65+i-26);
            }
        }
        Random r = new Random();
        String result = "";
        for (int i = 0; i < 4; i++) {
            int randomChar = r.nextInt(chs.length);
            char randomChar2 = chs[randomChar];
            result = result + randomChar2;
        }
        int [] number = {0,1,2,3,4,5,6,7,8,9};
        int randomNum = r.nextInt(number.length);
        System.out.println(result+randomNum);
    }
}*/

/*
public class day2 {评委打分
    static void main() {
        int [] scores = new int [5];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < scores.length; ) {
            System.out.println("请输入评委的打分");
            int score = sc.nextInt();
            if(score>=0 && score<=100){
                scores[i] = score;
                i++;
            }else{
                System.out.println("输入错误");
            }
        }
        int max = scores[0];
        for (int i = 0; i < scores.length; i++) {
            if (max < scores[i]){
                max = scores[i];
            }
        }
        int min= scores[0];
        for (int i = 0; i < scores.length; i++) {
            if (min > scores[i]){
                min = scores[i];
            }
        }
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum = sum + scores[i];
        }
        int avg = sum-min-max;
        System.out.println(avg/(scores.length-2));
    }
}
*/

/*
public class day2{复制一个数组
    static void main() {
        int [] arr1 = {1,2,3,4};
        int [] arr2 = new int[arr1.length];
        for (int i = 0; i < arr1.length; i++) {
            int copy = arr1[i];
            arr2[i] = copy;
        }
        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i]);
        }
    }
}
*/
//public class day2{打乱数组
//    static void main() {
//        int [] arr1 = {6,18,38,52,648};
//        Random r = new Random();
//        for (int i = 0; i < arr1.length; i++) {
//            int randomIndex = r.nextInt(arr1.length);
//            int temp = arr1[i];
//            arr1[i] = arr1[randomIndex];
//            arr1[randomIndex] = temp;
//        }
//        for (int i = 0; i < arr1.length; i++) {
//            System.out.println(arr1[i]);
//        }
//    }
//}
//
