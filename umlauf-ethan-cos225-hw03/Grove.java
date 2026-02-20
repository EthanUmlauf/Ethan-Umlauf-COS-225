public class Grove {
    private Tree[] trees = new Tree[18];
    private String name;

    public Grove(String name){
        this.name = name;
    }

    public int plant(Tree t){
        for (int i = 0; i < trees.length; i++){
            if (trees[i] == null) {
                trees[i] = t;
                return i;
            }
        }
        return -1;
    }

    public Tree remove(int index){
        Tree temp = trees[index];
        trees[index] = null;
        return temp;
    }

    public String toString(){
        int count = 0;
        for (int i = 0; i < trees.length; i++){
            if (trees[i] != null){
                count++;
            }
        }
        return name + " has " + count + " trees.";
    }
}
