public class Demo {
    public static void main(String[] args) {
        //this is for char array
        char[] arr= {'v','k','p'};
        System.out.println(arr[2]);

        // but for string we have to use "charAt(i)" not variable name
        //for finding specific character

        String str= "Hello Vivek";
        //char ch= str[7]; // in java aisa koi feature nhi h but c++ me ye kam krta hai
        char ch= str.charAt(7);
        System.out.println(ch);
       // System.out.println(str.charAt(4));


    }
}
