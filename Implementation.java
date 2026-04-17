class Node {
    int val;
    Node left;
    Node right;

    Node(int val) {
        this.val = val;
    }
}

public class Implementation {
    public static void main(String[] args) {

        //a yha pr root hai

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
        System.out.println();
        System.out.println(size(a));
        System.out.println(sum(a));
    }

    private static int  sum(Node a) {
       if(a==null)return 0;
       return a.val + sum(a.left) + sum(a.right);
    }

    private static int size(Node a) {
        if (a == null)
            return 0;
        return 1 + size(a.left) + size(a.right);
    }

    private static void display(Node a) {
        if (a == null)
            return;
        System.out.print(a.val);
        display(a.left);
        display(a.right);
    }
}
