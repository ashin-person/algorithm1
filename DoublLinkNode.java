/**
 * 双向链表节点 类
 */
public class DoublLinkNode<T> {
    /**
     * 节点数据
     */
    private T data;
    /**
     * 下一个节点
     */
    private DoublLinkNode<T> next;
    /**
     * 上一个节点
     */
    private DoublLinkNode<T> pre;

    public DoublLinkNode(T data) {
        this.data = data;
    }

    public DoublLinkNode(T data, DoublLinkNode<T> next, DoublLinkNode<T> pre) {
        this.data = data;
        this.next = next;
        this.pre = pre;
    }
}
