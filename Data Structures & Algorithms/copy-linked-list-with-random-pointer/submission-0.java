/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {

        Node temp = head;
        HashMap<Node,Node> hashMap = new HashMap<>();

        while(temp != null){
            Node newNode = new Node(temp.val);
            hashMap.put(temp,newNode);
            temp = temp.next;
        }

        temp =  head;
        while(temp != null){
            Node copiedNode = hashMap.get(temp);
            copiedNode.next = hashMap.get(temp.next);
            copiedNode.random = hashMap.get(temp.random);
            temp = temp.next;
        }
        return hashMap.get(head);
    }
}
