class Node {
    int val;
    Node left;
    Node right;

    Node(int val) {
        this.val = val;
    }
}

public class LevelsOfBinaryTree {
    public static void main(String[] args) {
         Node a = new Node(3);
        Node b = new Node(4);
        Node c = new Node(2);
        Node d = new Node(-1);
        Node e = new Node(1);
        Node f = new Node(6);
        Node g = new Node(9);
        a.left = b;
        b.left = d;
        b.right = e;
        a.right = c;
        c.left = f;
        c.right = g;
        display(a);
        System.out.println(level(a));
        
    }
       private static void display(Node a) {
        if (a == null)
            return;
        System.out.print(a.val);
        display(a.left);
        display(a.right);
    }
  static  int level(Node a){
        if(a==null)return 0;
        return 1 + Math.max(level(a.left),level(a.right));
    }
}
