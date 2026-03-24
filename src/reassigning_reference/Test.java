package reassigning_reference;

public class Test {

    int value;

    void change(Test t)
    {
        t = new Test();
        t.value = 66;
    }

    public static void main(String[] args) {
        Test obj = new Test();
        obj.value = 20;
        obj.change(obj);
        System.out.println(obj.value);
    }
}
