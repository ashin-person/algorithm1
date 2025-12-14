import java.util.ArrayList;
import java.util.List;

/**
 * 自定义的单向链表
 */
public class NodeList {
    /**
     * 链表的头结点
     */
    private Node head;
    /**
     * 链表的大小
     */
    private int size;
    public NodeList() {
        head = null;
        size = 0;
    }

    //链表的操作
    //1.

    //添加节点到链表末尾
    public void addTail(String data){
        //判断是链表是否有节点，如果没有，则添加节点，作为表头。如果有节点，需要找到最后一个节点，将原来最后一个节点的next节点设置为新加的节点
        Node newNode = new Node(data);
        if (head==null){
            this.head = newNode;
        }else{
            //找到最后一个节点
            Node current = head;
            while (current.getNext()!=null){
                current = current.getNext();
            }
            current.setNext(newNode);
        }
        this.size++;
    }

    //2..指定位置添加元素
    public void addToIndex(int dex,String data){
        //校验长度是否大于索引
        if (dex>this.size||dex<0){
            System.out.println("索引超出范围");
            throw new RuntimeException("索引超出范围");

        } else if (dex==0) {
            Node newNode = new Node(data);
            Node current = this.head;
            this.head = newNode;
            newNode.setNext(current);
        } else if (dex==size) {
            addTail(data);
        }else {
            Node newNode = new Node(data);
            //索引位置小于链表长度
            Node current = this.head;
            for(int i=1;i<dex;i++){
                current = current.getNext();
            }
            Node currentNext = current.getNext();
            current.setNext(newNode);
            newNode.setNext(currentNext);
            this.size++;
        }

    }


    //4.删除元素
    public void delNode(int index){
        //校验索引是否合法
        if (index>this.size){
            System.out.println("索引超出范围");
            throw new RuntimeException("索引超出范围");
        }
        if (this.size==0){
            System.out.println("链表为空");
            throw new RuntimeException("链表为空");
        }

        if (index==0){
            this.head = head.getNext();

        }else {
            Node current = this.head;
            for (int i = 1; i < index; i++) {
                current = current.getNext();
            }
            Node currentNext = current.getNext();
            current.setNext(currentNext.getNext());
        }
        this.size--;
    }

    //5.查找元素
    public String findNode(int index){
        //校验索引是否合法
        if (index>this.size||index<0){
            System.out.println("索引超出范围");
            throw new RuntimeException("索引超出范围");
        }
        Node current = this.head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current.getData();
    }

    public void printNodeList(){
        /*List<String> list = new ArrayList<String>();
        if (this.size>0){
            for (Node current = this.head;current!=null;current = current.getNext()){
                list.add(current.getData());
            }
        }else {
            list.add("链表为空");
        }
        System.out.println(list);*/
        Node current = this.head;

        while (current!=null){
            System.out.println(current.getData()+" -> ");
            current = current.getNext();
        }
    }


    public static void main(String[] args) {
        NodeList nodeList = new NodeList();
        nodeList.addTail("1");
        nodeList.addTail("2");
        nodeList.addTail("3");
        nodeList.addTail("4");
        nodeList.printNodeList();
        nodeList.addToIndex(0,"5");
        nodeList.printNodeList();
        nodeList.delNode(4);
        nodeList.printNodeList();
        System.out.println(nodeList.findNode(0));
    }

}
