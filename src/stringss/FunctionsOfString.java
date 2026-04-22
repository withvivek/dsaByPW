package stringss;

public class FunctionsOfString {
    public static void main(String[] args) {
/*
    //1.lenth() and charAt(i);
        //this is for char array
        char[] arr= {'v','k','p'};
        System.out.println(arr[2]);
        // but for string we have to use "charAt(i)" not variable name
        //for finding specific character

        String str= "Hello Vivek";
        //char ch= str[7]; // in java aisa koi feature nhi h but c++ me ye kam krta hai
        char ch= str.charAt(7);
        System.out.println(ch);
        System.out.println(str.length());
        // System.out.println(str.charAt(4)); */

        System.out.println("2.indexOf('c') and compareTo()");
        //2.indexOf('c') and compareTo()

    //    String str= "Vivek Yadav";
      //  int idx= str.indexOf('a');
        //System.out.println(idx);

        //.compareTo()
 //       String str= "Hello"; //H=H =0
   //     String gtr= "Hello";
     //   System.out.println(str.compareTo(gtr));

       // String ptr= "Hello"; //H>D = positive any number
        //String rtr= "Dello";
        //System.out.println(ptr.compareTo(rtr));

        String xtr= "Hello"; //H<h =  return negavtive any number
        String ytr= "hello";
        System.out.println(xtr.compareTo(ytr));

    }
}
