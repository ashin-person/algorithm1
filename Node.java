/**
 *  Node 单向节点 类
 */
public class Node {
    /**
     * 节点数据
     */
    private String data;
    /**
     * 下一个节点
     */
    private Node next;

    public Node(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
