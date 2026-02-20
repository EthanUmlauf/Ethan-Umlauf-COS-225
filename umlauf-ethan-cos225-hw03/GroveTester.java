public class GroveTester {
    public static void main(String[] args){
        Grove grove1 = new Grove("Grove 1");
        System.out.println(grove1);

        for (int i = 1; i <= 6; i++){
            Tree t = new Tree(i, 17, "Spruce");
            grove1.plant(t);
        }
        System.out.println(grove1);

        grove1.remove(2);
        grove1.remove(4);

        System.out.println(grove1);

        Tree maple = new Tree(7, 33, "Maple");
        grove1.plant(maple);

        System.out.println(grove1);
    }
}
