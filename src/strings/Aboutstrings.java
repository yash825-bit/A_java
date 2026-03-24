package strings;

public class Aboutstrings {
    public static void main(String[] args)
    {
        String str1 = "Yash";
        String str2 = new String("Yash");
        String str3 = str2.intern();

        System.out.println(str1.equals(str2));
        System.out.println(str1 == str2);
        System.out.println(str1 == str3);
    }
}
