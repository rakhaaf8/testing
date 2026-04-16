public class DoubleLinkedList {
    Node head, tail;
    int size = 0;

    void init() {
        head = null;
    }

    boolean isEmpty() {
        return size == 0;
    }

    int size() {
        return size;
    }

    void addFirst(Node data) {
        if (isEmpty()) {
            head = data;
            tail = data;
        } else {
            data.next = head;
            head.prev = data;
            head = data;
        }
        size++;
    }

    void addLast(Node data) {
        if (isEmpty()) {
            head = data;
            tail = data;
        } else {
            tail.next = data;
            data.prev = tail;
            tail = data;
        }
        size++;
    }

    void print() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data+" - ");
            current = current.next;
        }
    }

    void printReverse() {
        Node current = tail;
        while (current != null) {
            System.out.print(current.data + (current.prev != null ? " <-> " : ""));
            current = current.prev;
        }
        System.out.println();
    }

    Node findNode(Object data) {
        Node current = head;
        while (current != null) {
            if (current.data.equals(data))
                return current;
            current = current.next;
        }
        return null;
    }

    Node findNodeAt(int index) {
        if (index < 0 || index >= size)
            return null;
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    void removeAt(int index) {
        if (index < 0 || index >= size)
            return;
        Node target = findNodeAt(index);
        if (target == head) {
            head = head.next;
            if (head != null)
                head.prev = null;
        } else if (target == tail) {
            tail = tail.prev;
            if (tail != null)
                tail.next = null;
        } else {
            target.prev.next = target.next;
            target.next.prev = target.prev;
        }
        size--;
    }

    // d. Menghapus node dengan nilai data tertentu [cite: 538]
    void removeByData(Object data) {
        Node target = findNode(data);
        if (target != null) {
            if (target == head) {
                head = head.next;
                if (head != null)
                    head.prev = null;
            } else if (target == tail) {
                tail = tail.prev;
                if (tail != null)
                    tail.next = null;
            } else {
                target.prev.next = target.next;
                target.next.prev = target.prev;
            }
            size--;
        }
    }

    // e. Menambah node di posisi (index) ke-n [cite: 539]
    void insertAt(int index, Node newNode) {
        if (index < 0 || index > size)
            return;
        if (index == 0)
            addFirst(newNode);
        else if (index == size)
            addLast(newNode);
        else {
            Node target = findNodeAt(index);
            newNode.next = target;
            newNode.prev = target.prev;
            target.prev.next = newNode;
            target.prev = newNode;
            size++;
        }
    }

    // f. Menambah node setelah node dengan nilai data tertentu [cite: 540]
    void insertAfter(Object targetData, Node newNode) {
        Node target = findNode(targetData);
        if (target != null) {
            newNode.next = target.next;
            newNode.prev = target;
            if (target.next != null)
                target.next.prev = newNode;
            target.next = newNode;
            if (target == tail)
                tail = newNode;
            size++;
        }
    }

    // g. Menambah node sebelum node dengan nilai data tertentu [cite: 542]
    void insertBefore(Object targetData, Node newNode) {
        Node target = findNode(targetData);
        if (target != null) {
            newNode.prev = target.prev;
            newNode.next = target;
            if (target.prev != null)
                target.prev.next = newNode;
            target.prev = newNode;
            if (target == head)
                head = newNode;
            size++;
        }
    }

    // public static void main(String[] args) {
    // DoubleLinkedList list = new DoubleLinkedList();

    // Node nodeA = new Node("A");
    // Node nodeB = new Node("B");
    // Node nodeC = new Node("C");

    // list.addLast(nodeA);
    // System.out.println("head: " + list.head.data);
    // System.out.println("tail: " + list.tail.data);

    // list.addLast(nodeB);
    // System.out.println("head: " + list.head.data);
    // System.out.println("tail: " + list.tail.data);

    // list.addLast(nodeC);
    // System.out.println("head: " + list.head.data);
    // System.out.println("tail: " + list.tail.data);

    // list.print();

    // System.out.println("Next of B: " + nodeB.next.data);
    // System.out.println("Prev of B: " + nodeB.prev.data);

    // list.printReverse();
    // }

    public static void main(String[] args) {
        DoubleLinkedList list = new DoubleLinkedList();

        // Persiapan data awal: A - B - C
        list.addLast(new Node("A"));
        list.addLast(new Node("B"));
        list.addLast(new Node("C"));
        System.out.println("=== Data Awal DLL: A <-> B <-> C ===");

        // a. findNode
        Node nA = list.findNode("B");
        System.out.println("a. Cari node 'B': " + (nA != null ? "Ditemukan" : "null"));

        // b. findNodeAt
        Node nB = list.findNodeAt(2);
        System.out.println("b. Cari node index 2: " + (nB != null ? nB.data : "null"));

        // c. removeAt (Hapus index 1 / Node 'B')
        list.removeAt(1);
        System.out.print("c. Hapus index 1: ");
        list.print();
System.out.println();
        // d. removeByData (Hapus data 'C')
        list.removeByData("C");
        System.out.print("d. Hapus data 'C': ");
        list.print();

        // Reset data untuk test insert: Sekarang list cuma ada [A]
        list.addLast(new Node("E")); // List: A <-> E
System.out.println();
        // e. insertAt (Tambah 'X' di index 1)
        list.insertAt(1, new Node("X"));
        System.out.print("e. Tambah 'X' di index 1: ");
        list.print();
System.out.println();
        // f. insertAfter (Tambah 'Y' setelah 'X')
        list.insertAfter("X", new Node("Y"));
        System.out.print("f. Tambah 'Y' setelah 'X': ");
        list.print();
System.out.println();
        // g. insertBefore (Tambah 'W' sebelum 'X')
        list.insertBefore("X", new Node("W"));
        System.out.print("g. Tambah 'W' sebelum 'X': ");
        list.print();
System.out.println();
        System.out.print("Cek urutan akhir (printReverse): ");
        list.printReverse();
    }
}