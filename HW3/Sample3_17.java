package HW3;

public class Sample3_17 {
    public static void main(String[] args) {
        // 附註：Source 1497 誤植為 "Hello;
        // 根據上下文應為 "Hello"
        String str = "Hello";

        char ch1 = str.charAt(0); // 取得第一個字元 'H'
        char ch2 = str.charAt(1); // 取得第二個字元 'e'

        int len = str.length(); // 取得字串長度 5

        System.out.println(str + "的第一個字元是" + ch1);
        System.out.println(str + "的第二個字元是" + ch2);
        System.out.println(str + "的長度是" + len);
    }
}