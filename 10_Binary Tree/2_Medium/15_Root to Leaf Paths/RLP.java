//https://www.geeksforgeeks.org/problems/root-to-leaf-paths/1

import java.util.*;

class Node
{
    int data;
    Node left;
    Node right;
    Node(int val)
    {
        this.data = val;
        left = null;
        right = null;
    }
}
public class RLP {

    private void printL(Node root, ArrayList<Integer> list,
                        ArrayList<ArrayList<Integer>> ans) {

        if (root == null) return;

        list.add(root.data);

        if (root.left == null && root.right == null) {
            ans.add(new ArrayList<>(list));
        } 
        else {
            printL(root.left, list, ans);
            printL(root.right, list, ans);
        }

        // Backtracking
        list.remove(list.size() - 1);
    }

    public ArrayList<ArrayList<Integer>> paths(Node root) {

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();

        if (root == null) return ans;

        printL(root, list, ans);

        return ans;
    }

    public static void main(String args[]){

    }
}