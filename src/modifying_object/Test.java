package modifying_object;

public class Test {
    int value;
    void change(Test t)
    {
        t.value = 50;
    }
    public static void main(String[] args)
    {
        Test obj = new Test();
        obj.value = 20;
        obj.change(obj);
        System.out.println(obj.value);
    }
}




