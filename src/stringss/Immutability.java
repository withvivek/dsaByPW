package stringss;

public class Immutability {
    public static void main(String[] args) {
        String s1="Vivek";
     // s1.charAt(0)='f';  it will give error

        // we cant modify string but we can return new string as jugad😂
       // s1="Fivek";
        s1='F'+s1.substring(1,5);
        System.out.println(s1);

        
    }
}
