//Q2. Program to find no. of objects created out of a class using ‘static’ modifier.

class ObjectCount {
    static int count = 0;
    ObjectCount() {
        count++;
    }
    public static void main(String[] args) {
        ObjectCount obj1 = new ObjectCount();
        ObjectCount obj2 = new ObjectCount();
        ObjectCount obj3 = new ObjectCount();
        ObjectCount obj4 = new ObjectCount();
        System.out.println("Number of objects created = " + count);
    }
}